# 基于 Spring Boot 的在线报修工单管理系统

实践课全栈项目：前端页面增删改查 → 后端业务处理 → 数据库持久化，三个用户角色协同完成报修工单全流程。

## 技术栈与分工
| 层 | 技术 | 负责什么 |
|---|---|---|
| 前端 | HTML+CSS+原生JS(fetch) | 页面展示、表单交互、增删改查 |
| 后端 | Spring Boot 2.7 + MyBatis(Controller-Service-Mapper) | 接收请求、业务逻辑、REST接口 |
| 数据库 | MySQL 8.0 | 持久化存储用户与工单 |

## 三个角色与协同流程
- 报修用户 USER：提交报修单、查看我的报修进度
- 维修工 WORKER：查看派给自己的工单、开始处理、完成并填写说明
- 管理员 ADMIN：查看全部工单、派单给维修工、管理用户

协同主流程：用户提交报修(待派单) → 管理员派单给维修工(已派单) → 维修工开始处理(处理中) → 完成(已完成) → 用户查看结果。

## 目录结构
```
repair-system/
├── pom.xml
├── sql/schema.sql                建库建表+初始数据
├── src/main/java/com/example/repair/
│   ├── RepairApplication.java     启动入口
│   ├── common/Result.java         统一返回结果
│   ├── entity/                    User / Repair 实体
│   ├── mapper/                    MyBatis 数据库访问
│   ├── service/                   业务逻辑
│   └── controller/                REST 接口
└── src/main/resources/
    ├── application.yml            数据库配置
    └── static/                    login/index/worker/admin.html
```

## 运行步骤
1. 建库：`mysql -u root -p < sql/schema.sql`
2. 改 `application.yml` 里的数据库用户名/密码为你自己的
3. 启动：`mvn spring-boot:run`（或在 IDEA 运行 RepairApplication）
4. 访问：`http://localhost:8080/login.html`

## 演示账号（密码均 123456）
- 管理员：admin　维修工：worker1 / worker2　用户：user1 / user2

## 主要接口
| 方法 | URL | 作用 | 角色 |
|---|---|---|---|
| POST | /api/user/login | 登录 | 全部 |
| POST | /api/repair | 提交报修 | 用户 |
| GET | /api/repair/my/{userId} | 我的报修 | 用户 |
| GET | /api/repair/worker/{workerId} | 派给我的工单 | 维修工 |
| PUT | /api/repair/{id}/start | 开始处理 | 维修工 |
| PUT | /api/repair/{id}/complete | 完成并填说明 | 维修工 |
| GET | /api/repair/list | 全部工单 | 管理员 |
| PUT | /api/repair/{id}/assign?workerId= | 派单 | 管理员 |
| GET | /api/user/workers | 维修工列表 | 管理员 |
