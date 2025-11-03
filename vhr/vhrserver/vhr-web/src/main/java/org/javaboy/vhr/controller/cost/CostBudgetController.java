package org.javaboy.vhr.controller.cost;

import org.javaboy.vhr.model.CostBudget;
import org.javaboy.vhr.model.RespBean;
import org.javaboy.vhr.service.CostBudgetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cost/budget")
public class CostBudgetController {
    @Autowired
    CostBudgetService costBudgetService;

    @GetMapping("/")
    public List<CostBudget> getAllCostBudgets() {
        return costBudgetService.getAllCostBudgets();
    }

    @GetMapping("/{id}")
    public CostBudget getCostBudgetById(@PathVariable Integer id) {
        return costBudgetService.getCostBudgetById(id);
    }

    @PostMapping("/")
    public RespBean addCostBudget(@RequestBody CostBudget costBudget) {
        if (costBudgetService.addCostBudget(costBudget) == 1) {
            return RespBean.ok("添加成功!");
        }
        return RespBean.error("添加失败!");
    }

    @PutMapping("/")
    public RespBean updateCostBudget(@RequestBody CostBudget costBudget) {
        if (costBudgetService.updateCostBudget(costBudget) == 1) {
            return RespBean.ok("更新成功!");
        }
        return RespBean.error("更新失败!");
    }

    @DeleteMapping("/{id}")
    public RespBean deleteCostBudgetById(@PathVariable Integer id) {
        if (costBudgetService.deleteCostBudgetById(id) == 1) {
            return RespBean.ok("删除成功!");
        }
        return RespBean.error("删除失败!");
    }

    @GetMapping("/type-target-year-month")
    public CostBudget getCostBudgetByTypeTargetYearMonth(
            @RequestParam Integer type,
            @RequestParam Integer targetId,
            @RequestParam Integer year,
            @RequestParam Integer month) {
        return costBudgetService.getCostBudgetByTypeTargetYearMonth(type, targetId, year, month);
    }
}
