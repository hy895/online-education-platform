package com.example.onlineeducationplatform.mapper;

import com.example.onlineeducationplatform.model.Comment;
import java.util.List;

public interface CommentMapper {
    // 新增评论
    void insert(Comment comment);

    // 根据用户ID查询评论
    List<Comment> findByUserId(Integer userId);

    // 查询所有评论
    List<Comment> findAll();
}