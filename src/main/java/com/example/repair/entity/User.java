package com.example.repair.entity;

import lombok.Data;
import java.time.LocalDateTime;

/** 用户表 t_user。role: USER 报修用户 / WORKER 维修工 / ADMIN 管理员 */
@Data
public class User {
    private Long id;
    private String username;
    private String password;
    private String role;
    private String phone;
    private LocalDateTime createTime;
}
