package org.javaboy.vhr.mapper;

import org.apache.ibatis.annotations.Param;
import org.javaboy.vhr.model.CostAlert;

import java.util.List;

public interface CostAlertMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(CostAlert record);

    int insertSelective(CostAlert record);

    CostAlert selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(CostAlert record);

    int updateByPrimaryKey(CostAlert record);

    List<CostAlert> getAllCostAlerts();

    List<CostAlert> getCostAlertsByTypeTargetYearMonth(@Param("type") String type, @Param("targetId") Integer targetId, @Param("year") Integer year, @Param("month") Integer month);

    List<CostAlert> getCostAlertsByYearAndMonth(@Param("year") Integer year, @Param("month") Integer month);

    List<CostAlert> getUnprocessedCostAlerts();

    int processCostAlert(@Param("id") Integer id);
}