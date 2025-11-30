package com.sismics.reader.core.dao.jpa.dto;

import java.util.Date;

/**
 * User article DTO.
 *
 * @author jtremeaux 
 */
public class UserArticleDto {
    /**
     * User article ID.
     */
    private String id;
    
    /**
     * Date the user read this article.
     */
    private Long readTimestamp;

    /**
     * Date the user star this article.
     */
    private Long starTimestamp;
    
    /**
     * Feed title.
     */
    private String feedTitle;

    /**
     * Feed subscription ID.
     */
    private String feedSubscriptionId;
    
    /**
     * Feed subscription title.
     */
    private String feedSubscriptionTitle;
    
    /**
     * Article DTO instance.
     */
    private ArticleDto articleDto;

    /**
     * Getter of id.
     *
     * @return id
     */
    public String getId() {
        return id;
    }

    /**
     * Setter of id.
     *
     * @param id id
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Getter of readTimestamp.
     *
     * @return readTimestamp
     */
    public Long getReadTimestamp() {
        return readTimestamp;
    }

    /**
     * Setter of readTimestamp.
     *
     * @param readTimestamp readTimestamp
     */
    public void setReadTimestamp(Long readTimestamp) {
        this.readTimestamp = readTimestamp;
    }
    
    /**
     * Getter of starTimestamp.
     *
     * @return starTimestamp
     */
    public Long getStarTimestamp() {
        return starTimestamp;
    }

    /**
     * Setter of starTimestamp.
     *
     * @param starTimestamp starTimestamp
     */
    public void setStarTimestamp(Long starTimestamp) {
        this.starTimestamp = starTimestamp;
    }

    /**
     * Getter of feedTitle.
     *
     * @return feedTitle
     */
    public String getFeedTitle() {
        return feedTitle;
    }

    /**
     * Setter of feedTitle.
     *
     * @param feedTitle feedTitle
     */
    public void setFeedTitle(String feedTitle) {
        this.feedTitle = feedTitle;
    }

    /**
     * Getter of feedSubscriptionId.
     *
     * @return feedSubscriptionId
     */
    public String getFeedSubscriptionId() {
        return feedSubscriptionId;
    }

    /**
     * Setter of feedSubscriptionId.
     *
     * @param feedSubscriptionId feedSubscriptionId
     */
    public void setFeedSubscriptionId(String feedSubscriptionId) {
        this.feedSubscriptionId = feedSubscriptionId;
    }

    /**
     * Getter of feedSubscriptionTitle.
     *
     * @return feedSubscriptionTitle
     */
    public String getFeedSubscriptionTitle() {
        return feedSubscriptionTitle;
    }

    /**
     * Setter of feedSubscriptionTitle.
     *
     * @param feedSubscriptionTitle feedSubscriptionTitle
     */
    public void setFeedSubscriptionTitle(String feedSubscriptionTitle) {
        this.feedSubscriptionTitle = feedSubscriptionTitle;
    }

    /**
     * Getter of articleDto.
     *
     * @return articleDto
     */
    public ArticleDto getArticleDto() {
        return articleDto;
    }

    /**
     * Setter of articleDto.
     *
     * @param articleDto articleDto
     */
    public void setArticleDto(ArticleDto articleDto) {
        this.articleDto = articleDto;
    }

    /**
     * Getter of articleId.
     *
     * @return articleId
     */
    public String getArticleId() {
        return articleDto != null ? articleDto.getId() : null;
    }

    /**
     * Setter of articleId.
     *
     * @param articleId articleId
     */
    public void setArticleId(String articleId) {
        if (articleDto == null) {
            articleDto = new ArticleDto();
        }
        articleDto.setId(articleId);
    }

    /**
     * Getter of articleUrl.
     *
     * @return articleUrl
     */
    public String getArticleUrl() {
        return articleDto != null ? articleDto.getUrl() : null;
    }

    /**
     * Setter of articleUrl.
     *
     * @param articleUrl articleUrl
     */
    public void setArticleUrl(String articleUrl) {
        if (articleDto == null) {
            articleDto = new ArticleDto();
        }
        articleDto.setUrl(articleUrl);
    }

    /**
     * Getter of articleGuid.
     *
     * @return articleGuid
     */
    public String getArticleGuid() {
        return articleDto != null ? articleDto.getGuid() : null;
    }

    /**
     * Setter of articleGuid.
     *
     * @param articleGuid articleGuid
     */
    public void setArticleGuid(String articleGuid) {
        if (articleDto == null) {
            articleDto = new ArticleDto();
        }
        articleDto.setGuid(articleGuid);
    }

    /**
     * Getter of articleTitle.
     *
     * @return articleTitle
     */
    public String getArticleTitle() {
        return articleDto != null ? articleDto.getTitle() : null;
    }

    /**
     * Setter of articleTitle.
     *
     * @param articleTitle articleTitle
     */
    public void setArticleTitle(String articleTitle) {
        if (articleDto == null) {
            articleDto = new ArticleDto();
        }
        articleDto.setTitle(articleTitle);
    }

    /**
     * Getter of articleCreator.
     *
     * @return articleCreator
     */
    public String getArticleCreator() {
        return articleDto != null ? articleDto.getCreator() : null;
    }

    /**
     * Setter of articleCreator.
     *
     * @param articleCreator articleCreator
     */
    public void setArticleCreator(String articleCreator) {
        if (articleDto == null) {
            articleDto = new ArticleDto();
        }
        articleDto.setCreator(articleCreator);
    }

    /**
     * Getter of articleDescription.
     *
     * @return articleDescription
     */
    public String getArticleDescription() {
        return articleDto != null ? articleDto.getDescription() : null;
    }

    /**
     * Setter of articleDescription.
     *
     * @param articleDescription articleDescription
     */
    public void setArticleDescription(String articleDescription) {
        if (articleDto == null) {
            articleDto = new ArticleDto();
        }
        articleDto.setDescription(articleDescription);
    }

    /**
     * Getter of articleCommentUrl.
     *
     * @return articleCommentUrl
     */
    public String getArticleCommentUrl() {
        return articleDto != null ? articleDto.getCommentUrl() : null;
    }

    /**
     * Setter of articleCommentUrl.
     *
     * @param articleCommentUrl articleCommentUrl
     */
    public void setArticleCommentUrl(String articleCommentUrl) {
        if (articleDto == null) {
            articleDto = new ArticleDto();
        }
        articleDto.setCommentUrl(articleCommentUrl);
    }

    /**
     * Getter of articleCommentCount.
     *
     * @return articleCommentCount
     */
    public Integer getArticleCommentCount() {
        return articleDto != null ? articleDto.getCommentCount() : null;
    }

    /**
     * Setter of articleCommentCount.
     *
     * @param articleCommentCount articleCommentCount
     */
    public void setArticleCommentCount(Integer articleCommentCount) {
        if (articleDto == null) {
            articleDto = new ArticleDto();
        }
        articleDto.setCommentCount(articleCommentCount);
    }

    /**
     * Getter of articleEnclosureUrl.
     *
     * @return articleEnclosureUrl
     */
    public String getArticleEnclosureUrl() {
        return articleDto != null ? articleDto.getEnclosureUrl() : null;
    }

    /**
     * Setter of articleEnclosureUrl.
     *
     * @param articleEnclosureUrl articleEnclosureUrl
     */
    public void setArticleEnclosureUrl(String articleEnclosureUrl) {
        if (articleDto == null) {
            articleDto = new ArticleDto();
        }
        articleDto.setEnclosureUrl(articleEnclosureUrl);
    }

    /**
     * Getter of articleEnclosureLength.
     *
     * @return articleEnclosureLength
     */
    public Integer getArticleEnclosureLength() {
        return articleDto != null ? articleDto.getEnclosureCount() : null;
    }

    /**
     * Setter of articleEnclosureLength.
     *
     * @param articleEnclosureLength articleEnclosureLength
     */
    public void setArticleEnclosureLength(Integer articleEnclosureLength) {
        if (articleDto == null) {
            articleDto = new ArticleDto();
        }
        articleDto.setEnclosureCount(articleEnclosureLength);
    }

    /**
     * Getter of articleEnclosureType.
     *
     * @return articleEnclosureType
     */
    public String getArticleEnclosureType() {
        return articleDto != null ? articleDto.getEnclosureType() : null;
    }

    /**
     * Setter of articleEnclosureType.
     *
     * @param articleEnclosureType articleEnclosureType
     */
    public void setArticleEnclosureType(String articleEnclosureType) {
        if (articleDto == null) {
            articleDto = new ArticleDto();
        }
        articleDto.setEnclosureType(articleEnclosureType);
    }

    /**
     * Getter of articlePublicationTimestamp.
     *
     * @return articlePublicationTimestamp
     */
    public Long getArticlePublicationTimestamp() {
        return articleDto != null && articleDto.getPublicationDate() != null ? articleDto.getPublicationDate().getTime() : null;
    }

    /**
     * Setter of articlePublicationTimestamp.
     *
     * @param articlePublicationTimestamp articlePublicationTimestamp
     */
    public void setArticlePublicationTimestamp(Long articlePublicationTimestamp) {
        if (articleDto == null) {
            articleDto = new ArticleDto();
        }
        if (articlePublicationTimestamp != null) {
            articleDto.setPublicationDate(new Date(articlePublicationTimestamp));
        } else {
            articleDto.setPublicationDate(null);
        }
    }
}
