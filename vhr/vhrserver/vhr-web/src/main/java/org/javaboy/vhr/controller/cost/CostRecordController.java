package org.javaboy.vhr.controller.cost;

import org.javaboy.vhr.model.CostRecord;
import org.javaboy.vhr.model.CostSummary;
import org.javaboy.vhr.model.RespBean;
import org.javaboy.vhr.service.CostRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cost/record")
public class CostRecordController {
    @Autowired
    CostRecordService costRecordService;

    @GetMapping("/")
    public List<CostRecord> getAllCostRecords() {
        return costRecordService.getAllCostRecords();
    }

    @GetMapping("/{id}")
    public CostRecord getCostRecordById(@PathVariable Integer id) {
        return costRecordService.getCostRecordById(id);
    }

    @PostMapping("/")
    public RespBean addCostRecord(@RequestBody CostRecord costRecord) {
        if (costRecordService.addCostRecord(costRecord) == 1) {
            return RespBean.ok("添加成功!");
        }
        return RespBean.error("添加失败!");
    }

    @PutMapping("/")
    public RespBean updateCostRecord(@RequestBody CostRecord costRecord) {
        if (costRecordService.updateCostRecord(costRecord) == 1) {
            return RespBean.ok("更新成功!");
        }
        return RespBean.error("更新失败!");
    }

    @DeleteMapping("/{id}")
    public RespBean deleteCostRecordById(@PathVariable Integer id) {
        if (costRecordService.deleteCostRecordById(id) == 1) {
            return RespBean.ok("删除成功!");
        }
        return RespBean.error("删除失败!");
    }

    @GetMapping("/employee/{employeeId}")
    public List<CostRecord> getCostRecordsByEmployeeId(@PathVariable Integer employeeId) {
        return costRecordService.getCostRecordsByEmployeeId(employeeId);
    }

    @GetMapping("/summary/department")
    public CostSummary getCostSummaryByDepartmentIdYearAndMonth(
            @RequestParam Integer departmentId,
            @RequestParam Integer year,
            @RequestParam Integer month) {
        return costRecordService.getCostSummaryByDepartmentIdYearAndMonth(departmentId, year, month);
    }

    @GetMapping("/summary/position")
    public CostSummary getCostSummaryByPositionIdYearAndMonth(
            @RequestParam Integer positionId,
            @RequestParam Integer year,
            @RequestParam Integer month) {
        return costRecordService.getCostSummaryByPositionIdYearAndMonth(positionId, year, month);
    }
}
