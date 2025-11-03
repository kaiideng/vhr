package org.javaboy.vhr.service;

import org.javaboy.vhr.mapper.CostRecordMapper;
import org.javaboy.vhr.model.CostRecord;
import org.javaboy.vhr.model.CostSummary;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CostRecordService {
    @Autowired
    CostRecordMapper costRecordMapper;

    public List<CostRecord> getAllCostRecords() {
        return costRecordMapper.getAllCostRecords();
    }

    public CostRecord getCostRecordById(Integer id) {
        return costRecordMapper.selectByPrimaryKey(id);
    }

    public Integer addCostRecord(CostRecord costRecord) {
        // 计算总金额
        costRecord.setTotalAmount(costRecord.getSalaryAmount() + costRecord.getSocialSecurityAmount() + costRecord.getTrainingAmount());
        return costRecordMapper.insertSelective(costRecord);
    }

    public Integer updateCostRecord(CostRecord costRecord) {
        // 重新计算总金额
        costRecord.setTotalAmount(costRecord.getSalaryAmount() + costRecord.getSocialSecurityAmount() + costRecord.getTrainingAmount());
        return costRecordMapper.updateByPrimaryKeySelective(costRecord);
    }

    public Integer deleteCostRecordById(Integer id) {
        return costRecordMapper.deleteByPrimaryKey(id);
    }

    public List<CostRecord> getCostRecordsByEmployeeId(Integer employeeId) {
        return costRecordMapper.getCostRecordsByEmployeeId(employeeId);
    }

    public CostSummary getCostSummaryByDepartmentIdYearAndMonth(Integer departmentId, Integer year, Integer month) {
        return costRecordMapper.getCostSummaryByDepartmentIdYearAndMonth(departmentId, year, month);
    }

    public CostSummary getCostSummaryByPositionIdYearAndMonth(Integer positionId, Integer year, Integer month) {
        return costRecordMapper.getCostSummaryByPositionIdYearAndMonth(positionId, year, month);
    }
}
