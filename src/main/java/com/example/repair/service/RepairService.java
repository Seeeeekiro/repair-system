package com.example.repair.service;

import com.example.repair.entity.Repair;
import com.example.repair.mapper.RepairMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class RepairService {
    @Autowired private RepairMapper repairMapper;

    /** 用户提交报修，初始状态 PENDING（待派单） */
    public Repair submit(Repair r){ repairMapper.insert(r); return r; }

    /** 管理员派单给某维修工，状态 -> ASSIGNED */
    public void assign(Long id, Long workerId){ repairMapper.assign(id, workerId); }

    /** 维修工接单/开始处理，状态 -> PROCESSING */
    public void startProcessing(Long id){ repairMapper.updateStatus(id, "PROCESSING"); }

    /** 维修工完成并填写处理说明，状态 -> DONE */
    public void complete(Long id, String result){ repairMapper.complete(id, result); }

    /** 新增：维修工退回需求单业务逻辑 */
    public void reject(Long id){ repairMapper.reject(id); }

    public List<Repair> listByUser(Long userId){ return repairMapper.listByUser(userId); }
    public List<Repair> listByWorker(Long workerId){ return repairMapper.listByWorker(workerId); }
    public List<Repair> listAll(){ return repairMapper.listAll(); }

    /** 删除工单（管理员删除 / 用户撤销待派单工单） */
    public void delete(Long id){ repairMapper.delete(id); }
}