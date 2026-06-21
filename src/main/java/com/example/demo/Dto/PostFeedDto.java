package com.example.demo.Dto;

import java.time.LocalDate;

public class PostFeedDto {

    private Long postId;
    private String title;
    private String content;
    private String username;
    private LocalDate createdDate;

    public PostFeedDto(Long postId, String title, String content, String username, LocalDate createdDate) {
        this.postId = postId;
        this.title = title;
        this.content = content;
        this.username = username;
        this.createdDate = createdDate;
    }

    public Long getPostId() {
        return postId;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }

    public String getUsername() {
        return username;
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }
}