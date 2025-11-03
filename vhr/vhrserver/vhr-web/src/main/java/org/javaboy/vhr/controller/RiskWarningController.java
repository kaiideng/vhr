package org.javaboy.vhr.controller;

import org.javaboy.vhr.model.RiskWarning;
import org.javaboy.vhr.model.RespBean;
import org.javaboy.vhr.service.RiskWarningService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/risk-warning")
public class RiskWarningController {
    @Autowired
    RiskWarningService riskWarningService;
    
    @GetMapping("/")
    public RespBean getAllRiskWarnings() {
        List<RiskWarning> riskWarnings = riskWarningService.getAllRiskWarnings();
        return RespBean.ok("获取成功", riskWarnings);
    }
    
    @GetMapping("/employee/{eid}")
    public RespBean getRiskWarningsByEid(@PathVariable Integer eid) {
        List<RiskWarning> riskWarnings = riskWarningService.getRiskWarningsByEid(eid);
        return RespBean.ok("获取成功", riskWarnings);
    }
    
    @GetMapping("/type/{warningType}")
    public RespBean getRiskWarningsByType(@PathVariable Integer warningType) {
        List<RiskWarning> riskWarnings = riskWarningService.getRiskWarningsByType(warningType);
        return RespBean.ok("获取成功", riskWarnings);
    }
    
    @GetMapping("/level/{warningLevel}")
    public RespBean getRiskWarningsByLevel(@PathVariable String warningLevel) {
        List<RiskWarning> riskWarnings = riskWarningService.getRiskWarningsByLevel(warningLevel);
        return RespBean.ok("获取成功", riskWarnings);
    }
    
    @GetMapping("/unprocessed")
    public RespBean getUnprocessedRiskWarnings() {
        List<RiskWarning> riskWarnings = riskWarningService.getUnprocessedRiskWarnings();
        return RespBean.ok("获取成功", riskWarnings);
    }
    
    @GetMapping("/date-range")
    public RespBean getRiskWarningsByDateRange(@RequestParam Date startDate, @RequestParam Date endDate) {
        List<RiskWarning> riskWarnings = riskWarningService.getRiskWarningsByDateRange(startDate, endDate);
        return RespBean.ok("获取成功", riskWarnings);
    }
    
    @PostMapping("/")
    public RespBean addRiskWarning(@RequestBody RiskWarning riskWarning) {
        int result = riskWarningService.addRiskWarning(riskWarning);
        if (result == 1) {
            return RespBean.ok("添加成功");
        }
        return RespBean.error("添加失败");
    }
    
    @PutMapping("/")
    public RespBean updateRiskWarning(@RequestBody RiskWarning riskWarning) {
        int result = riskWarningService.updateRiskWarning(riskWarning);
        if (result == 1) {
            return RespBean.ok("更新成功");
        }
        return RespBean.error("更新失败");
    }
    
    @PutMapping("/process")
    public RespBean processRiskWarning(@RequestParam Integer id, @RequestParam Integer processedBy, @RequestParam String processResult) {
        int result = riskWarningService.processRiskWarning(id, processedBy, processResult);
        if (result == 1) {
            return RespBean.ok("处理成功");
        }
        return RespBean.error("处理失败");
    }
    
    @DeleteMapping("/{id}")
    public RespBean deleteRiskWarning(@PathVariable Integer id) {
        int result = riskWarningService.deleteRiskWarning(id);
        if (result == 1) {
            return RespBean.ok("删除成功");
        }
        return RespBean.error("删除失败");
    }
    
    @GetMapping("/{id}")
    public RespBean getRiskWarningById(@PathVariable Integer id) {
        RiskWarning riskWarning = riskWarningService.getRiskWarningById(id);
        return RespBean.ok("获取成功", riskWarning);
    }
}
