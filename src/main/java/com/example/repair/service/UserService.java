package com.example.repair.service;

import com.example.repair.entity.User;
import com.example.repair.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserService {
    @Autowired private UserMapper userMapper;

    public User register(User user){
        if (userMapper.findByUsername(user.getUsername()) != null) throw new RuntimeException("用户名已存在");
        if (user.getRole()==null) user.setRole("USER");
        userMapper.insert(user);
        return user;
    }
    public User login(String username, String password){
        User u = userMapper.findByUsername(username);
        if (u==null || !u.getPassword().equals(password)) throw new RuntimeException("用户名或密码错误");
        return u;
    }
    public List<User> listAll(){ return userMapper.findAll(); }
    public List<User> listWorkers(){ return userMapper.findByRole("WORKER"); }
}
