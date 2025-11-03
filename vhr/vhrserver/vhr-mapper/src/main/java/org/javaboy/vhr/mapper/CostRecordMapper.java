package org.javaboy.vhr.mapper;

import org.apache.ibatis.annotations.Param;
import org.javaboy.vhr.model.CostRecord;
import org.javaboy.vhr.model.CostSummary;

import java.util.List;

public interface CostRecordMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(CostRecord record);

    int insertSelective(CostRecord record);

    CostRecord selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(CostRecord record);

    int updateByPrimaryKey(CostRecord record);

    List<CostRecord> getAllCostRecords();

    List<CostRecord> getCostRecordsByEmployeeId(@Param("employeeId") Integer employeeId);

    List<CostRecord> getCostRecordsByYearAndMonth(@Param("year") Integer year, @Param("month") Integer month);

    List<CostRecord> getCostRecordsByEmployeeIdYearAndMonth(@Param("employeeId") Integer employeeId, @Param("year") Integer year, @Param("month") Integer month);

    List<CostSummary> getCostSummaryByYearAndMonth(@Param("year") Integer year, @Param("month") Integer month);

    List<CostSummary> getCostSummaryByDepartmentIdYearAndMonth(@Param("departmentId") Integer departmentId, @Param("year") Integer year, @Param("month") Integer month);

    List<CostSummary> getCostSummaryByPositionIdYearAndMonth(@Param("positionId") Integer positionId, @Param("year") Integer year, @Param("month") Integer month);
}