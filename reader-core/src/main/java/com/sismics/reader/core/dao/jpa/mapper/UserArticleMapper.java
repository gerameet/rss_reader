package com.sismics.reader.core.dao.jpa.mapper;

import com.sismics.reader.core.dao.jpa.dto.UserArticleDto;
import com.sismics.reader.core.dao.jpa.dto.ArticleDto;
import com.sismics.util.jpa.ResultMapper;

import java.sql.Timestamp;
import java.util.Date;

/**
 * @author jtremeaux
 */
public class UserArticleMapper extends ResultMapper<UserArticleDto> {
    @Override
    public UserArticleDto map(Object[] o) {
        int i = 0;
        UserArticleDto dto = new UserArticleDto();
        dto.setId(stringValue(o[i++]));
        Timestamp readTimestamp = (Timestamp) o[i++];
        if (readTimestamp != null) {
            dto.setReadTimestamp(readTimestamp.getTime());
        }
        Timestamp starTimestamp = (Timestamp) o[i++];
        if (starTimestamp != null) {
            dto.setStarTimestamp(starTimestamp.getTime());
        }
        dto.setFeedTitle(stringValue(o[i++]));
        dto.setFeedSubscriptionId(stringValue(o[i++]));
        dto.setFeedSubscriptionTitle(stringValue(o[i++]));

        // Create and set ArticleDto
        ArticleDto articleDto = new ArticleDto();
        articleDto.setId(stringValue(o[i++]));
        articleDto.setUrl(stringValue(o[i++]));
        articleDto.setGuid(stringValue(o[i++]));
        articleDto.setTitle(stringValue(o[i++]));
        articleDto.setCreator(stringValue(o[i++]));
        articleDto.setDescription(stringValue(o[i++]));
        articleDto.setCommentUrl(stringValue(o[i++]));
        articleDto.setCommentCount(intValue(o[i++]));
        articleDto.setEnclosureUrl(stringValue(o[i++]));
        articleDto.setEnclosureCount(intValue(o[i++]));
        articleDto.setEnclosureType(stringValue(o[i++]));
        articleDto.setPublicationDate((Timestamp) o[i] != null ? new Date(((Timestamp) o[i]).getTime()) : null);

        dto.setArticleDto(articleDto);

        return dto;
    }
}
