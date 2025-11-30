package com.sismics.reader.core.dao.jpa.dto;

/**
 * Category DTO.
 * Represents a category in the subscription tree.
 */
public class CategoryDto {
    /**
     * Category ID.
     */
    private String categoryId;

    /**
     * Category parent ID.
     */
    private String categoryParentId;

    /**
     * Category name.
     */
    private String categoryName;

    /**
     * True if this category is folded in the subscriptions tree.
     */
    private boolean categoryFolded;

    /**
     * Getter of categoryId.
     *
     * @return categoryId
     */
    public String getCategoryId() {
        return categoryId;
    }

    /**
     * Setter of categoryId.
     *
     * @param categoryId categoryId
     */
    public void setCategoryId(String categoryId) {
        this.categoryId = categoryId;
    }

    /**
     * Getter of categoryParentId.
     *
     * @return categoryParentId
     */
    public String getCategoryParentId() {
        return categoryParentId;
    }

    /**
     * Setter of categoryParentId.
     *
     * @param categoryParentId categoryParentId
     */
    public void setCategoryParentId(String categoryParentId) {
        this.categoryParentId = categoryParentId;
    }

    /**
     * Getter of categoryName.
     *
     * @return categoryName
     */
    public String getCategoryName() {
        return categoryName;
    }

    /**
     * Setter of categoryName.
     *
     * @param categoryName categoryName
     */
    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    /**
     * Getter of categoryFolded.
     *
     * @return categoryFolded
     */
    public boolean isCategoryFolded() {
        return categoryFolded;
    }

    /**
     * Setter of categoryFolded.
     *
     * @param categoryFolded categoryFolded
     */
    public void setCategoryFolded(boolean categoryFolded) {
        this.categoryFolded = categoryFolded;
    }
}

