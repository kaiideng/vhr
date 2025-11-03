package org.javaboy.vhr.service;

import org.javaboy.vhr.mapper.RiskWarningMapper;
import org.javaboy.vhr.model.RiskWarning;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class RiskWarningService {
    @Autowired
    RiskWarningMapper riskWarningMapper;
    
    public List<RiskWarning> getAllRiskWarnings() {
        return riskWarningMapper.getAllRiskWarnings();
    }
    
    public List<RiskWarning> getRiskWarningsByEid(Integer eid) {
        return riskWarningMapper.getRiskWarningsByEid(eid);
    }
    
    public List<RiskWarning> getRiskWarningsByType(Integer warningType) {
        return riskWarningMapper.getRiskWarningsByType(warningType);
    }
    
    public List<RiskWarning> getRiskWarningsByLevel(String warningLevel) {
        return riskWarningMapper.getRiskWarningsByLevel(warningLevel);
    }
    
    public List<RiskWarning> getUnprocessedRiskWarnings() {
        return riskWarningMapper.getUnprocessedRiskWarnings();
    }
    
    public List<RiskWarning> getRiskWarningsByDateRange(Date startDate, Date endDate) {
        return riskWarningMapper.getRiskWarningsByDateRange(startDate, endDate);
    }
    
    public Integer addRiskWarning(RiskWarning riskWarning) {
        return riskWarningMapper.insertSelective(riskWarning);
    }
    
    public Integer updateRiskWarning(RiskWarning riskWarning) {
        return riskWarningMapper.updateByPrimaryKeySelective(riskWarning);
    }
    
    public Integer deleteRiskWarning(Integer id) {
        return riskWarningMapper.deleteByPrimaryKey(id);
    }
    
    public RiskWarning getRiskWarningById(Integer id) {
        return riskWarningMapper.selectByPrimaryKey(id);
    }
    
    public Integer processRiskWarning(Integer id, Integer processedBy, String processResult) {
        RiskWarning riskWarning = new RiskWarning();
        riskWarning.setId(id);
        riskWarning.setProcessed(1);
        riskWarning.setProcessedBy(processedBy);
        riskWarning.setProcessResult(processResult);
        riskWarning.setProcessTime(new Date());
        return riskWarningMapper.updateByPrimaryKeySelective(riskWarning);
    }
}
