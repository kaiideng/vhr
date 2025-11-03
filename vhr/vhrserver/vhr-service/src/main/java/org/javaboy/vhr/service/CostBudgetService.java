package org.javaboy.vhr.service;

import org.javaboy.vhr.mapper.CostBudgetMapper;
import org.javaboy.vhr.model.CostBudget;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CostBudgetService {
    @Autowired
    CostBudgetMapper costBudgetMapper;

    public List<CostBudget> getAllCostBudgets() {
        return costBudgetMapper.getAllCostBudgets();
    }

    public CostBudget getCostBudgetById(Integer id) {
        return costBudgetMapper.selectByPrimaryKey(id);
    }

    public Integer addCostBudget(CostBudget costBudget) {
        return costBudgetMapper.insertSelective(costBudget);
    }

    public Integer updateCostBudget(CostBudget costBudget) {
        return costBudgetMapper.updateByPrimaryKeySelective(costBudget);
    }

    public Integer deleteCostBudgetById(Integer id) {
        return costBudgetMapper.deleteByPrimaryKey(id);
    }

    public CostBudget getCostBudgetByTypeTargetYearMonth(Integer type, Integer targetId, Integer year, Integer month) {
        return costBudgetMapper.getCostBudgetByTypeTargetYearMonth(type, targetId, year, month);
    }
}
