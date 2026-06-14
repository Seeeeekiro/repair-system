package com.example.repair.mapper;

import com.example.repair.entity.Repair;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface RepairMapper {
    @Insert("INSERT INTO t_repair(user_id,title,description,location,category,status,create_time) " +
            "VALUES(#{userId},#{title},#{description},#{location},#{category},'PENDING',NOW())")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Repair r);

    // 报修人查自己的工单（带出维修工名）
    @Select("SELECT r.*, w.username AS workerName FROM t_repair r " +
            "LEFT JOIN t_user w ON r.worker_id=w.id WHERE r.user_id=#{userId} ORDER BY r.id DESC")
    List<Repair> listByUser(Long userId);

    // 维修工查派给自己的工单（带出报修人名）
    @Select("SELECT r.*, u.username AS userName FROM t_repair r " +
            "JOIN t_user u ON r.user_id=u.id WHERE r.worker_id=#{workerId} ORDER BY r.id DESC")
    List<Repair> listByWorker(Long workerId);

    // 管理员查全部工单
    @Select("SELECT r.*, u.username AS userName, w.username AS workerName FROM t_repair r " +
            "JOIN t_user u ON r.user_id=u.id LEFT JOIN t_user w ON r.worker_id=w.id ORDER BY r.id DESC")
    List<Repair> listAll();

    @Select("SELECT * FROM t_repair WHERE id=#{id}")
    Repair findById(Long id);

    // 管理员派单：指定维修工并置为已派单
    @Update("UPDATE t_repair SET worker_id=#{workerId}, status='ASSIGNED' WHERE id=#{id}")
    int assign(@Param("id") Long id, @Param("workerId") Long workerId);

    @Update("UPDATE t_repair SET status=#{status} WHERE id=#{id}")
    int updateStatus(@Param("id") Long id, @Param("status") String status);

    // 维修工完成：填写处理说明、置完成、记完成时间
    @Update("UPDATE t_repair SET status='DONE', result=#{result}, finish_time=NOW() WHERE id=#{id}")
    int complete(@Param("id") Long id, @Param("result") String result);

    /**
     * 新增：维修工修不了退回工单
     * 将状态恢复为 'PENDING'（待派单），同时将绑定的维修工字段 worker_id 清空置为 NULL
     */
    @Update("UPDATE t_repair SET status='PENDING', worker_id=NULL WHERE id=#{id} AND (status='ASSIGNED' OR status='PROCESSING')")
    int reject(@Param("id") Long id);

    // 删除工单
    @Delete("DELETE FROM t_repair WHERE id=#{id}")
    int delete(Long id);
}