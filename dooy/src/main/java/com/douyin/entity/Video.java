package com.douyin.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Video {
    private Long id;
    private Long userId;
    private Integer categoryId;
    private String title;
    private String videoUrl;
    private String coverUrl;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private Integer isDelete;
}