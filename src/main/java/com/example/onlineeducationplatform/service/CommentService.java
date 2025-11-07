package com.example.onlineeducationplatform.service;

import com.example.onlineeducationplatform.model.Comment;
import java.util.List;

public interface CommentService {
    // 提交评论
    void addComment(Comment comment);

    // 获取用户的所有评论
    List<Comment> getCommentsByUserId(Integer userId);

    // 获取所有评论
    List<Comment> getAllComments();
}