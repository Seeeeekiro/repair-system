package com.example.repair.mapper;

import com.example.repair.entity.User;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface UserMapper {
    @Select("SELECT * FROM t_user WHERE username = #{username}")
    User findByUsername(String username);

    @Select("SELECT * FROM t_user")
    List<User> findAll();

    // 管理员派单时取维修工列表
    @Select("SELECT * FROM t_user WHERE role = #{role}")
    List<User> findByRole(String role);

    @Insert("INSERT INTO t_user(username,password,role,phone,create_time) VALUES(#{username},#{password},#{role},#{phone},NOW())")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(User user);
}
