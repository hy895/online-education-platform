package com.example.onlineeducationplatform.mapper;

import com.example.onlineeducationplatform.model.User;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;
/**
 * 用户数据访问接口（MyBatis Mapper）
 * @Mapper：MyBatis注解，标识该接口为Mapper接口，自动生成实现类
 */

public interface UserMapper {
    List<User> findAll();
    User findById(Integer id);
    void insert(User user);
    void update(User user);
    void delete(Integer id);
}