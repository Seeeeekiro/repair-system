package com.example.repair.controller;

import com.example.repair.common.Result;
import com.example.repair.entity.Repair;
import com.example.repair.service.RepairService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/repair")
public class RepairController {
    @Autowired private RepairService repairService;

    /** 用户提交报修 POST /api/repair */
    @PostMapping
    public Result submit(@RequestBody Repair r){
        try { return Result.ok(repairService.submit(r)); }
        catch (Exception e){ return Result.fail(e.getMessage()); }
    }

    /** 我的报修 GET /api/repair/my/{userId} */
    @GetMapping("/my/{userId}")
    public Result my(@PathVariable Long userId){ return Result.ok(repairService.listByUser(userId)); }

    /** 派给我的工单 GET /api/repair/worker/{workerId} */
    @GetMapping("/worker/{workerId}")
    public Result worker(@PathVariable Long workerId){ return Result.ok(repairService.listByWorker(workerId)); }

    /** 全部工单 GET /api/repair/list（管理员） */
    @GetMapping("/list")
    public Result list(){ return Result.ok(repairService.listAll()); }

    /** 管理员派单 PUT /api/repair/{id}/assign?workerId= */
    @PutMapping("/{id}/assign")
    public Result assign(@PathVariable Long id, @RequestParam Long workerId){
        repairService.assign(id, workerId); return Result.ok();
    }

    /** 维修工开始处理 PUT /api/repair/{id}/start */
    @PutMapping("/{id}/start")
    public Result start(@PathVariable Long id){ repairService.startProcessing(id); return Result.ok(); }

    /** 维修工完成并填写说明 PUT /api/repair/{id}/complete  body:{result} */
    @PutMapping("/{id}/complete")
    public Result complete(@PathVariable Long id, @RequestBody Map<String,String> body){
        repairService.complete(id, body.get("result")); return Result.ok();
    }

    /** 新增：维修工修不了，退回需求单到 admin  PUT /api/repair/{id}/reject */
    @PutMapping("/{id}/reject")
    public Result reject(@PathVariable Long id){
        repairService.reject(id); return Result.ok();
    }

    /** 删除工单 DELETE /api/repair/{id}（管理员删除 / 用户撤销） */
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Long id){ repairService.delete(id); return Result.ok(); }
}