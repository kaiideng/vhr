package org.javaboy.vhr.mapper;

import org.apache.ibatis.annotations.Param;
import org.javaboy.vhr.model.CostBudget;

import java.util.List;

public interface CostBudgetMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(CostBudget record);

    int insertSelective(CostBudget record);

    CostBudget selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(CostBudget record);

    int updateByPrimaryKey(CostBudget record);

    List<CostBudget> getAllCostBudgets();

    CostBudget getCostBudgetByTypeTargetYearMonth(@Param("type") String type, @Param("targetId") Integer targetId, @Param("year") Integer year, @Param("month") Integer month);

    List<CostBudget> getCostBudgetsByTypeAndTargetId(@Param("type") String type, @Param("targetId") Integer targetId);

    List<CostBudget> getCostBudgetsByYearAndMonth(@Param("year") Integer year, @Param("month") Integer month);
}