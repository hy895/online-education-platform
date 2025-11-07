package com.example.onlineeducationplatform.model;

import java.util.Date;

public class Comment {
    private Integer id;             // 评论ID
    private Integer userId;         // 评论用户ID（关联users表）
    private String content;         // 评论内容
    private Date createTime;        // 评论时间

    // getter和setter
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public Date getCreateTime() { return createTime; }
    public void setCreateTime(Date createTime) { this.createTime = createTime; }
}