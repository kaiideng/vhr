package org.javaboy.vhr.mapper;

import org.javaboy.vhr.model.RiskWarning;

import java.util.Date;
import java.util.List;

public interface RiskWarningMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(RiskWarning record);

    int insertSelective(RiskWarning record);

    RiskWarning selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(RiskWarning record);

    int updateByPrimaryKey(RiskWarning record);
    
    List<RiskWarning> getRiskWarningsByEid(Integer eid);
    
    List<RiskWarning> getRiskWarningsByType(Integer warningType);
    
    List<RiskWarning> getRiskWarningsByLevel(String warningLevel);
    
    List<RiskWarning> getUnprocessedRiskWarnings();
    
    List<RiskWarning> getRiskWarningsByDateRange(Date startDate, Date endDate);
    
    List<RiskWarning> getAllRiskWarnings();
}
