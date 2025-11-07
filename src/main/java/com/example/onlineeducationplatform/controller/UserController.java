package com.example.onlineeducationplatform.controller;

import com.example.onlineeducationplatform.model.User;
import com.example.onlineeducationplatform.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import com.example.onlineeducationplatform.service.CommentService;
import javax.servlet.http.HttpSession;
import com.example.onlineeducationplatform.model.Comment;
import java.util.List;
@RestController
@RequestMapping("/users")
@CrossOrigin("http://localhost:5173")
public class UserController {

    @Autowired
    private UserService userService;
    // 新增评论相关依赖
    @Autowired
    private CommentService commentService;
    // 获取所有用户
    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    // 获取单个用户
    @GetMapping("/{id}")
    public User getUserById(@PathVariable Integer id) {
        return userService.getUserById(id);
    }

    // 新增用户
    @PostMapping
    public String addUser(@RequestBody User user) {
        userService.addUser(user);
        return "新增成功";
    }

    // 更新用户
    @PutMapping("/{id}")
    public String updateUser(@PathVariable Integer id, @RequestBody User user) {
        userService.updateUser(id, user);
        return "更新成功";
    }

    // 删除用户
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Integer id) {
        userService.deleteUser(id);
        return "删除成功";
    }
    /**
     * 提交评论（关联用户ID）
     */
    @PostMapping("/{userId}/comments")
    public String addComment(@PathVariable Integer userId, @RequestBody Comment comment) {
        // 关联评论所属用户
        comment.setUserId(userId);
        commentService.addComment(comment);
        return "评论提交成功";
    }

    /**
     * 获取指定用户的所有评论
     */
    @GetMapping("/{userId}/comments")
    public List<Comment> getuserComments(@PathVariable Integer userId) {
        return commentService.getCommentsByUserId(userId);
    }

    /**
     * 获取所有评论（管理员视角）
     */
    @GetMapping("/comments")
    public List<Comment> getAllComments() {
        return commentService.getAllComments();
    }
}