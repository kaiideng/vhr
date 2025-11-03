package org.javaboy.vhr.service;

import org.javaboy.vhr.mapper.CostAlertMapper;
import org.javaboy.vhr.mapper.CostBudgetMapper;
import org.javaboy.vhr.mapper.CostRecordMapper;
import org.javaboy.vhr.model.CostAlert;
import org.javaboy.vhr.model.CostBudget;
import org.javaboy.vhr.model.CostRecord;
import org.javaboy.vhr.model.CostSummary;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class CostAlertService {
    @Autowired
    CostAlertMapper costAlertMapper;
    @Autowired
    CostBudgetMapper costBudgetMapper;
    @Autowired
    CostRecordMapper costRecordMapper;

    public List<CostAlert> getAllCostAlerts() {
        return costAlertMapper.getAllCostAlerts();
    }

    public CostAlert getCostAlertById(Integer id) {
        return costAlertMapper.selectByPrimaryKey(id);
    }

    public Integer addCostAlert(CostAlert costAlert) {
        costAlert.setAlertTime(new Date());
        costAlert.setProcessed(0); // 默认未处理
        return costAlertMapper.insertSelective(costAlert);
    }

    public Integer updateCostAlert(CostAlert costAlert) {
        return costAlertMapper.updateByPrimaryKeySelective(costAlert);
    }

    public Integer deleteCostAlertById(Integer id) {
        return costAlertMapper.deleteByPrimaryKey(id);
    }

    public List<CostAlert> getCostAlertsByTypeTargetYearMonth(Integer type, Integer targetId, Integer year, Integer month) {
        return costAlertMapper.getCostAlertsByTypeTargetYearMonth(type, targetId, year, month);
    }

    public List<CostAlert> getCostAlertsByYearAndMonth(Integer year, Integer month) {
        return costAlertMapper.getCostAlertsByYearAndMonth(year, month);
    }

    public List<CostAlert> getUnprocessedCostAlerts() {
        return costAlertMapper.getUnprocessedCostAlerts();
    }

    public Integer processCostAlert(Integer id) {
        return costAlertMapper.processCostAlert(id, new Date());
    }

    // 计算成本预警
    public void calculateCostAlerts(Integer year, Integer month) {
        // 获取所有成本记录
        List<CostRecord> costRecords = costRecordMapper.getAllCostRecords();
        
        // 按部门和岗位维度汇总成本
        // 这里简化处理，实际应该使用更高效的方式汇总
        for (CostRecord record : costRecords) {
            // 处理部门维度
            CostBudget deptBudget = costBudgetMapper.getCostBudgetByTypeTargetYearMonth(1, record.getDepartmentId(), year, month);
            if (deptBudget != null) {
                CostSummary deptSummary = costRecordMapper.getCostSummaryByDepartmentIdYearAndMonth(record.getDepartmentId(), year, month);
                if (deptSummary != null) {
                    checkAndCreateAlert(1, record.getDepartmentId(), year, month, deptSummary.getTotalAmount(), deptBudget.getTotalBudget());
                }
            }
            
            // 处理岗位维度
            CostBudget posBudget = costBudgetMapper.getCostBudgetByTypeTargetYearMonth(2, record.getPositionId(), year, month);
            if (posBudget != null) {
                CostSummary posSummary = costRecordMapper.getCostSummaryByPositionIdYearAndMonth(record.getPositionId(), year, month);
                if (posSummary != null) {
                    checkAndCreateAlert(2, record.getPositionId(), year, month, posSummary.getTotalAmount(), posBudget.getTotalBudget());
                }
            }
        }
    }
    
    // 检查是否需要创建预警
    private void checkAndCreateAlert(Integer type, Integer targetId, Integer year, Integer month, Double actualAmount, Double budgetAmount) {
        if (actualAmount == null || budgetAmount == null || budgetAmount == 0) {
            return;
        }
        
        double ratio = actualAmount / budgetAmount;
        Integer alertLevel = null;
        String alertMessage = null;
        
        if (ratio >= 1.2) {
            alertLevel = 1; // 严重预警
            alertMessage = String.format("%s成本超出预算20%%以上，实际金额：%.2f，预算金额：%.2f", type == 1 ? "部门" : "岗位", actualAmount, budgetAmount);
        } else if (ratio >= 1.1) {
            alertLevel = 2; // 中等预警
            alertMessage = String.format("%s成本超出预算10%%-20%%，实际金额：%.2f，预算金额：%.2f", type == 1 ? "部门" : "岗位", actualAmount, budgetAmount);
        } else if (ratio >= 1.0) {
            alertLevel = 3; // 轻度预警
            alertMessage = String.format("%s成本已达到预算，实际金额：%.2f，预算金额：%.2f", type == 1 ? "部门" : "岗位", actualAmount, budgetAmount);
        }
        
        if (alertLevel != null) {
            // 检查是否已经存在相同的预警
            List<CostAlert> existingAlerts = costAlertMapper.getCostAlertsByTypeTargetYearMonth(type, targetId, year, month);
            if (existingAlerts == null || existingAlerts.isEmpty()) {
                CostAlert alert = new CostAlert();
                alert.setType(type);
                alert.setTargetId(targetId);
                alert.setYear(year);
                alert.setMonth(month);
                alert.setAlertLevel(alertLevel);
                alert.setAlertMessage(alertMessage);
                addCostAlert(alert);
            }
        }
    }
}
