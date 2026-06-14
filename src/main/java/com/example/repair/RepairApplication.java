package com.example.repair;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/** 在线报修工单管理系统入口。启动后访问 http://localhost:8080/login.html */
@SpringBootApplication
public class RepairApplication {
    public static void main(String[] args) {
        SpringApplication.run(RepairApplication.class, args);
    }
}
