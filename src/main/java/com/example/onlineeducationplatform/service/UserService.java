package com.example.onlineeducationplatform.service;

import com.example.onlineeducationplatform.model.User;

import java.util.List;

/**
 * 用户服务接口（定义业务逻辑方法）
 */
public interface UserService {


    List<User> getAllUsers();


    User getUserById(Integer id);


    void addUser(User user);


    void updateUser(Integer id, User user);

    void deleteUser(Integer id);

}