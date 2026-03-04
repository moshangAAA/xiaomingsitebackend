package com.xiaoming.entity;

import com.xiaoming.common.BaseAuditableEntity;
import com.xiaoming.enums.CategoryEnum;
import com.xiaoming.enums.StatusEnum;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "biz_news")
public class News extends BaseAuditableEntity {

    @Column(nullable = false, length = 200, unique = true)
    private String title;

    @Column(length = 500)
    private String coverImageUrl;

    @Column(nullable = false, columnDefinition = "LONGTEXT")
    private String content;

    @Column(nullable = false, length = 50)
    @Enumerated(EnumType.STRING)
    private CategoryEnum category;

    @Column(nullable = false)
    private Integer viewCount = 0;

    /**
     * News status (draft/published/disabled/deleted)
     */
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private StatusEnum status = StatusEnum.DRAFT;

    /**
     * Publish time (only set when status is PUBLISHED)
     */
    @Column(name = "publish_time")
    private LocalDateTime publishTime;
}
