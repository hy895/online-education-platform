package com.example.onlineeducationplatform.service.impl;

import com.example.onlineeducationplatform.mapper.CommentMapper;
import com.example.onlineeducationplatform.model.Comment;
import com.example.onlineeducationplatform.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Date;
import java.util.List;

@Service
public class CommentServiceImpl implements CommentService {

    @Autowired
    private CommentMapper commentMapper;

    @Override
    public void addComment(Comment comment) {
        comment.setCreateTime(new Date()); // 自动填充当前时间
        commentMapper.insert(comment);
    }

    @Override
    public List<Comment> getCommentsByUserId(Integer userId) {
        return commentMapper.findByUserId(userId);
    }

    @Override
    public List<Comment> getAllComments() {
        return commentMapper.findAll();
    }
}