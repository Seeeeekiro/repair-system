package com.example.repair.entity;

import lombok.Data;
import java.time.LocalDateTime;

/** 报修工单表 t_repair。
 *  status: PENDING 待派单 / ASSIGNED 已派单 / PROCESSING 处理中 / DONE 已完成 */
@Data
public class Repair {
    private Long id;
    private Long userId;        // 外键 -> t_user.id（报修人）
    private Long workerId;      // 外键 -> t_user.id（维修工，派单后才有）
    private String title;
    private String description;
    private String location;
    private String category;    // 水电/网络/家具/其他
    private String status;
    private String result;      // 维修工填写的处理说明
    private LocalDateTime createTime;
    private LocalDateTime finishTime;
    // 非数据库字段，联表带出
    private String userName;
    private String workerName;
}
