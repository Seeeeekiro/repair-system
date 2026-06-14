package com.example.repair.controller;

import com.example.repair.common.Result;
import com.example.repair.entity.User;
import com.example.repair.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/user")
public class UserController {
    @Autowired private UserService userService;

    /** 注册 POST /api/user/register */
    @PostMapping("/register")
    public Result register(@RequestBody User user){
        try { return Result.ok(userService.register(user)); }
        catch (Exception e){ return Result.fail(e.getMessage()); }
    }

    /** 登录 POST /api/user/login */
    @PostMapping("/login")
    public Result login(@RequestBody Map<String,String> body){
        try {
            User u = userService.login(body.get("username"), body.get("password"));
            u.setPassword(null);
            return Result.ok(u);
        } catch (Exception e){ return Result.fail(e.getMessage()); }
    }

    /** 全部用户 GET /api/user/list（管理员） */
    @GetMapping("/list")
    public Result list(){ return Result.ok(userService.listAll()); }

    /** 维修工列表 GET /api/user/workers（管理员派单用） */
    @GetMapping("/workers")
    public Result workers(){ return Result.ok(userService.listWorkers()); }
}
