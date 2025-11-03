package org.javaboy.vhr.controller.cost;

import org.javaboy.vhr.model.CostAlert;
import org.javaboy.vhr.model.RespBean;
import org.javaboy.vhr.service.CostAlertService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cost/alert")
public class CostAlertController {
    @Autowired
    CostAlertService costAlertService;

    @GetMapping("/")
    public List<CostAlert> getAllCostAlerts() {
        return costAlertService.getAllCostAlerts();
    }

    @GetMapping("/{id}")
    public CostAlert getCostAlertById(@PathVariable Integer id) {
        return costAlertService.getCostAlertById(id);
    }

    @PostMapping("/")
    public RespBean addCostAlert(@RequestBody CostAlert costAlert) {
        if (costAlertService.addCostAlert(costAlert) == 1) {
            return RespBean.ok("添加成功!");
        }
        return RespBean.error("添加失败!");
    }

    @PutMapping("/")
    public RespBean updateCostAlert(@RequestBody CostAlert costAlert) {
        if (costAlertService.updateCostAlert(costAlert) == 1) {
            return RespBean.ok("更新成功!");
        }
        return RespBean.error("更新失败!");
    }

    @DeleteMapping("/{id}")
    public RespBean deleteCostAlertById(@PathVariable Integer id) {
        if (costAlertService.deleteCostAlertById(id) == 1) {
            return RespBean.ok("删除成功!");
        }
        return RespBean.error("删除失败!");
    }

    @GetMapping("/type-target-year-month")
    public List<CostAlert> getCostAlertsByTypeTargetYearMonth(
            @RequestParam Integer type,
            @RequestParam Integer targetId,
            @RequestParam Integer year,
            @RequestParam Integer month) {
        return costAlertService.getCostAlertsByTypeTargetYearMonth(type, targetId, year, month);
    }

    @GetMapping("/year-month")
    public List<CostAlert> getCostAlertsByYearAndMonth(
            @RequestParam Integer year,
            @RequestParam Integer month) {
        return costAlertService.getCostAlertsByYearAndMonth(year, month);
    }

    @GetMapping("/unprocessed")
    public List<CostAlert> getUnprocessedCostAlerts() {
        return costAlertService.getUnprocessedCostAlerts();
    }

    @PutMapping("/process/{id}")
    public RespBean processCostAlert(@PathVariable Integer id) {
        if (costAlertService.processCostAlert(id) == 1) {
            return RespBean.ok("处理成功!");
        }
        return RespBean.error("处理失败!");
    }

    @PostMapping("/calculate")
    public RespBean calculateCostAlerts(
            @RequestParam Integer year,
            @RequestParam Integer month) {
        try {
            costAlertService.calculateCostAlerts(year, month);
            return RespBean.ok("成本预警计算成功!");
        } catch (Exception e) {
            return RespBean.error("成本预警计算失败: " + e.getMessage());
        }
    }
}
