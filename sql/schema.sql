-- ============================================================
-- 在线报修工单管理系统 数据库脚本（MySQL 8.0）
-- 使用：mysql -u root -p < schema.sql
-- ============================================================
CREATE DATABASE IF NOT EXISTS repair DEFAULT CHARACTER SET utf8mb4;
USE repair;

-- 1. 用户表（USER 报修用户 / WORKER 维修工 / ADMIN 管理员）
DROP TABLE IF EXISTS t_user;
CREATE TABLE t_user (
    id          BIGINT PRIMARY KEY AUTO_INCREMENT,
    username    VARCHAR(50)  NOT NULL UNIQUE       COMMENT '用户名',
    password    VARCHAR(64)  NOT NULL              COMMENT '密码',
    role        VARCHAR(20)  NOT NULL              COMMENT 'USER/WORKER/ADMIN',
    phone       VARCHAR(20)                        COMMENT '手机号',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP
) COMMENT '用户表';

-- 2. 报修工单表
DROP TABLE IF EXISTS t_repair;
CREATE TABLE t_repair (
    id          BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id     BIGINT       NOT NULL             COMMENT '报修人ID，外键->t_user.id',
    worker_id   BIGINT                            COMMENT '维修工ID，派单后才有，外键->t_user.id',
    title       VARCHAR(100) NOT NULL             COMMENT '报修标题',
    description TEXT                              COMMENT '故障描述',
    location    VARCHAR(200)                      COMMENT '报修地点',
    category    VARCHAR(20)                       COMMENT '类别：水电/网络/家具/其他',
    status      VARCHAR(20)  NOT NULL DEFAULT 'PENDING' COMMENT 'PENDING待派单/ASSIGNED已派单/PROCESSING处理中/DONE已完成',
    result      VARCHAR(500)                      COMMENT '维修工处理说明',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    finish_time DATETIME                          COMMENT '完成时间',
    KEY idx_user (user_id),
    KEY idx_worker (worker_id),
    KEY idx_status (status)
) COMMENT '报修工单表';

-- ============================================================
-- 初始数据（密码均为明文 123456，仅教学演示）
-- ============================================================
INSERT INTO t_user(username,password,role,phone) VALUES
('admin','123456','ADMIN','13800000000'),
('worker1','123456','WORKER','13811111111'),
('worker2','123456','WORKER','13822222222'),
('user1','123456','USER','13900000001'),
('user2','123456','USER','13900000002');

INSERT INTO t_repair(user_id,worker_id,title,description,location,category,status,result,finish_time) VALUES
(4,NULL,'宿舍水龙头漏水','洗手台水龙头一直滴水，关不紧','3号楼512','水电','PENDING',NULL,NULL),
(4,2,'网络无法连接','房间网口插上不亮灯，无法上网','3号楼512','网络','PROCESSING',NULL,NULL),
(5,3,'桌椅损坏','椅子一条腿松动有安全隐患','图书馆三楼','家具','DONE','已更换新椅子',NOW());
