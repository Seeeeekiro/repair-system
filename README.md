# 高校维修工单管理系统

面向校园报修场景的全栈课程实践，通过报修用户、维修工和管理员三类页面，展示工单从提交、派单到处理完成的协作过程。

## 已实现功能

- 报修用户：注册登录、提交报修、查看自己的工单及处理结果。
- 维修工：查看派给自己的工单、开始处理、填写完工说明，也可退回无法处理的工单。
- 管理员：查看全部工单、派单、删除工单、查询用户和维修工。
- 联表查询展示报修人或维修工名称；工单保存状态、处理说明和完成时间。

## 技术栈

| 层次 | 技术 |
|---|---|
| 后端 | Java 8、Spring Boot 2.7.18、MyBatis 2.3.1 Starter |
| 数据库 | MySQL 8.0 |
| 前端 | HTML、CSS、原生 JavaScript、Fetch API |
| 构建 | Maven |

## 业务流程

```text
提交报修 → PENDING 待派单 → ASSIGNED 已派单 → PROCESSING 处理中 → DONE 已完成
                           └──── 退回 ────┴→ PENDING（清空维修工）
```

退回 SQL 仅处理 `ASSIGNED` / `PROCESSING` 工单。页面角色分工与后端权限控制是两个层面，当前服务端权限边界见文末。

## 目录结构

```text
repair-system/
├── pom.xml
├── sql/schema.sql                 建库、建表与演示数据
└── src/main/
    ├── java/com/example/repair/
    │   ├── controller/            REST 接口
    │   ├── service/               业务处理
    │   ├── mapper/                注解 SQL 与数据库访问
    │   ├── entity/                数据实体
    │   └── common/                统一响应
    └── resources/
        ├── application.yml       数据库及端口配置
        └── static/                页面和前端资源
```

## 本地运行

### 1. 获取项目与准备环境

安装 JDK 8（与 `pom.xml` 目标版本一致）、Maven 3.6+、MySQL 8.0，并确保 `java`、`mvn` 和 `mysql` 命令可用。

```bash
git clone https://github.com/Seeeeekiro/repair-system.git
cd repair-system
```

### 2. 导入演示数据

`sql/schema.sql` **包含 DROP TABLE，会重建同名表**。仅在新的本地演示数据库执行，不要用于已有业务数据库。

在仓库根目录运行 MySQL 客户端：

```text
mysql -u root -p
SOURCE sql/schema.sql;
exit
```

脚本会创建 `repair` 数据库、业务表和演示数据；上述 MySQL 客户端方式同样适用于 Windows PowerShell。

### 3. 配置与启动

修改 `src/main/resources/application.yml` 的数据库连接、用户名和密码，也可通过 `SPRING_DATASOURCE_URL`、`SPRING_DATASOURCE_USERNAME`、`SPRING_DATASOURCE_PASSWORD` 环境变量覆盖。请使用自己的本地密码。

```bash
mvn spring-boot:run
```

打开 [登录页面](http://localhost:8080/login.html)。前后端由同一 Spring Boot 服务提供，无需单独安装 Node.js。

### 4. 演示账号

仅用于脚本创建的本地演示环境，密码均为 `123456`。

| 角色 | 用户名 | 页面 |
|---|---|---|
| 管理员 | `admin` | `/admin.html` |
| 维修工 | `worker1` / `worker2` | `/worker.html` |
| 报修用户 | `user1` / `user2` | `/index.html` |

## 主要接口

所有路径均相对 `http://localhost:8080`；JSON 请求需设置 `Content-Type: application/json`。

| 方法 | 路径 | 作用 |
|---|---|---|
| POST | `/api/user/register` | 注册 |
| POST | `/api/user/login` | 登录，JSON 包含 username、password |
| GET | `/api/user/list` | 全部用户 |
| GET | `/api/user/workers` | 维修工列表 |
| POST | `/api/repair` | 提交工单 |
| GET | `/api/repair/my/{userId}` | 报修用户的工单 |
| GET | `/api/repair/worker/{workerId}` | 维修工收到的工单 |
| GET | `/api/repair/list` | 全部工单 |
| PUT | `/api/repair/{id}/assign?workerId=2` | 派单 |
| PUT | `/api/repair/{id}/start` | 开始处理 |
| PUT | `/api/repair/{id}/complete` | 完成，JSON 包含 result |
| PUT | `/api/repair/{id}/reject` | 退回待派单 |
| DELETE | `/api/repair/{id}` | 删除工单 |

提交工单的请求体示例（`userId` 使用实际用户 ID）：

```json
{"userId":4,"title":"宿舍网口故障","description":"插入网线后无法连接","location":"3号楼512","category":"网络"}
```

完成工单的请求体：

```json
{"result":"已检查并更换损坏的网络模块"}
```

## 建议演示顺序

1. 以 `user1` 登录并提交一条报修，记录新工单 ID。
2. 以 `admin` 登录，将工单派给 `worker1`。
3. 以 `worker1` 登录，开始处理、填写说明并完成。
4. 回到 `user1` 查看状态及处理结果。
5. 另建一条工单验证退回：派单后退回，检查状态恢复为 `PENDING` 且维修工被清空。

## 数据设计与当前边界

- `t_user` 保存用户角色，`t_repair` 保存工单；针对报修人、维修工和工单状态设置索引。
- 用户及维修工列表通过 JOIN 补充显示名称，完工时保存说明及时间。
- 删除接口和多数状态更新尚缺少完整的角色、归属及状态前置校验。
- 当前密码明文保存，角色页面未配套完善的服务端会话/令牌鉴权；仅适合本地学习演示。
- 正式使用前应加入密码哈希、响应字段脱敏、服务端授权和自动化测试。

## 常见问题

- 数据库连接失败：检查 MySQL 是否启动、端口和库名是否正确，以及本地用户名、密码是否匹配。
- 页面打开但无数据：确认已导入 SQL，检查浏览器网络请求和后端日志。
- 8080 端口被占用：停止占用进程或修改 `server.port`，并使用新端口打开页面。
- 两个演示项目都使用 8080：同时运行时为其中一个设置不同端口。

## 验证与项目状态

本文依据仓库源码整理。尚未在本文档整理环境中连接数据库、启动服务或执行完整端到端测试；启动步骤和接口示例用于本地复现，不代表已经通过运行验收。

建议先按上述流程完成手动联调，再补充正常路径、非法输入和权限边界的自动化测试。

## 许可

当前仓库未提供 LICENSE 文件。公开可见不等于已授予开源使用许可；如需复用、分发或用于商业场景，请先联系仓库作者。
