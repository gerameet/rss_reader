### Importing Libraries
import os
import subprocess
import requests
from github import Github
from time import sleep
import json
from datetime import datetime
import unittest
import shutil
import xml.etree.ElementTree as ET
from google import genai
import git
from git import Repo
import xml.etree.ElementTree as Xet
import pandas as pd
from github import Github, GithubException

### Initializing Google AI Client
client = genai.Client(api_key = "")
chat = client.chats.create(model = "gemini-2.0-flash")

### GitHub credentials
GITHUB_TOKEN = ""
REPO_NAME = "joeyajames/Java"
REPO_LINK = "https://github.com/joeyajames/Java.git"


# Step 1: Cloning Repo
repo = Repo.clone_from(REPO_LINK, REPO_NAME)


### Step 2:  Run PMD Analysis on Java Files in the Repository
def run_pmd_analysis(file_path):
    command = f"pmd check -d {file_path} -R rulesets/java/quickstart.xml -f xml -r pmd_report.xml"
    result = subprocess.run(command, shell=True, capture_output=True, text=True)
    return result.stdout

### Step 3: Convert PMD XML Report to CSV
def xml_to_csv():
    cols = ["Package", "File path", "Begin Line", "End Line", "Description", "Rule set", "Rule"]
    rows = []

    # Parse the XML file
    xmlparse = Xet.parse('pmd_report.xml')
    root = xmlparse.getroot()

    # Define the XML namespaces (because XML uses them)
    namespaces = {
        '': 'http://pmd.sourceforge.net/report/2.0.0'  # Default namespace
    }

    # Iterate through each file element in the XML
    for file_element in root.findall("file", namespaces):
        file_name = file_element.get("name")
        
        # Iterate through each violation in the file
        for violation in file_element.findall("violation", namespaces):
            beginline = violation.get("beginline")  # Line number where violation occurs
            endline = violation.get("endline")
            description = violation.text.strip() if violation.text else ""  # Description of the violation
            rule_set = violation.get("ruleset")  # Ruleset
            rule = violation.get("rule")  # The actual rule name
            
            # Package is extracted from the package attribute of the violation
            package = violation.get("package")
            
            # Append row to the list
            rows.append({
                "Package": package,
                "File path": file_name,
                "Begin Line": beginline,
                "End Line": endline,
                "Description": description,
                "Rule set": rule_set,
                "Rule": rule
            })

    # Convert the list of rows to a DataFrame
    df = pd.DataFrame(rows, columns=cols)

    # Write DataFrame to CSV
    df.to_csv('pmd_report.csv', index=False)

    print("CSV file 'pmd_report.csv' has been created.")

### Step 4:  Parse CSV to Dictionary
def csv_to_dict():
    df = pd.read_csv('pmd_report.csv')
    
    smells = {}
    
    for index, row in df.iterrows():
        # Checking if the 'Rule set' is 'Design'
        if row['Rule set'] == 'Design':
            row_data = row.drop('Rule set').to_dict()            
            smells[index] = row_data
            
    return smells


### get code from file
def fetch_code(file_path):
    file_path = REPO_NAME + file_path
    with open(file_path, 'r') as file:
        code_snippet = file.read()
    return code_snippet

### Step 5:  Create one prompt for each row of dict(one design violation)
def refactor_code(dict_smell):
    # For each row in dict smell create a prompt
    # for key, value in d.items():
        # print(f"{key}: {value}")
    changes ={}
    for smell in dict_smell.values():
        # print(smell)

        prompt = "Given design rule set violation : "
        file_path = smell['File path']
        for key, value in smell.items():
            # Add all attributes of one data point to the prompt
            # prompt += f"{dict_smell['rule']} in current file at line {dict_smell['line_number']}"
            prompt += f"with {value} as {key}, "
        # print(prompt)
        # return

        code_snippet = fetch_code(file_path)
        prompt += f"Find all desing smells in the code : {code_snippet}"
        refactored_code = refactor_one_file(prompt, file_path)
        changes[file_path] = refactored_code
        overwrite_file(file_path, refactored_code)
        print(f"Refactored code for {file_path}")

    create_pull_request(repo_name=REPO_NAME, base_branch='master', new_branch_name='refactore-branch', changes=changes)

    return

### USE LLM GENAI

def get_response(prompt):
    return chat.send_message(prompt).text

def overwrite_file(file_path, refactored_code):
    file_path = REPO_NAME + file_path
    with open(file_path, 'w') as file:
        file.write(refactored_code)

### Refactor for one prompt
def refactor_one_file(prompt, file_path):
    ai_design_smells = get_response(prompt)
    code_snippet = fetch_code(file_path)
    refactor_prompt = f"Refactor given code on basis of following design smells : {ai_design_smells} , code : {code_snippet}"    
    refactored_code = get_response(refactor_prompt)
    overwrite_file(file_path, refactored_code)
    # Assuming new_branch_name is defined and managed elsewhere in your script
    # create_pull_request(REPO_NAME, 'main', 'refactor-branch', file_path, refactored_code)
    return refactored_code


### PULL Requests
def create_pull_request(repo_name, base_branch, new_branch_name, changes):
    g = Github(GITHUB_TOKEN)
    repo = g.get_repo(repo_name)
    
    try:
        rate_limit = g.get_rate_limit().core
        if rate_limit.remaining == 0:
            print(f"Rate limit exceeded. Please wait until {rate_limit.reset}")
            return None

        # Check if PR already exists
        existing_prs = repo.get_pulls(state='open', 
                                    head=f"{repo.owner.login}:{new_branch_name}", 
                                    base=base_branch)
        if existing_prs.totalCount > 0:
            print(f"PR already exists: {existing_prs[0].html_url}")
            return existing_prs[0]
            
        # Create or get branch
        try:
            ref = repo.get_git_ref(f"heads/{new_branch_name}")
            # Reset branch to base if it exists
            base_sha = repo.get_branch(base_branch).commit.sha
            ref.edit(base_sha, force=True)
        except GithubException:
            # Create new branch
            base_sha = repo.get_branch(base_branch).commit.sha
            repo.create_git_ref(f"refs/heads/{new_branch_name}", base_sha)
        
        # Apply multiple file changes
        for file_path, new_content in changes.items():
            try:
                contents = repo.get_contents(file_path, ref=new_branch_name)
                repo.update_file(
                    contents.path,
                    f"Refactor {file_path}",
                    new_content,
                    contents.sha,
                    branch=new_branch_name
                )
            except GithubException as e:
                print(f"Failed to update {file_path}: {e}")
                continue
        
        # Create PR with more detailed description
        pr = repo.create_pull(
            title="Refactor: Address Design Smells",
            body="""
            ## Automated Code Refactoring
            
            This PR addresses the following design smells:
            - Files modified: {}
            - Refactoring rules applied: Design
            
            Please review the changes carefully.
            """.format(", ".join(changes.keys())),
            head=new_branch_name,
            base=base_branch
        )
        return pr
        
    except GithubException as e:
        if e.status == 403:
            print("Rate limit exceeded. Please wait.")
        else:
            print(f"Failed to create PR: {e}")
        return None



### Driver Code
if __name__ == "__main__":
    run_pmd_analysis(REPO_NAME)
    xml_to_csv()
    dict_smell = csv_to_dict()
    refactor_code(dict_smell)