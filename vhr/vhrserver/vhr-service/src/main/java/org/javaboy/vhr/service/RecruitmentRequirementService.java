package org.javaboy.vhr.service;

import org.javaboy.vhr.mapper.RecruitmentRequirementMapper;
import org.javaboy.vhr.model.RecruitmentRequirement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecruitmentRequirementService {
    @Autowired
    RecruitmentRequirementMapper recruitmentRequirementMapper;
    
    public List<RecruitmentRequirement> getAllRecruitmentRequirements() {
        return recruitmentRequirementMapper.getAllRecruitmentRequirements();
    }
    
    public List<RecruitmentRequirement> getRecruitmentRequirementsByStatus(Integer status) {
        return recruitmentRequirementMapper.getRecruitmentRequirementsByStatus(status);
    }
    
    public Integer addRecruitmentRequirement(RecruitmentRequirement recruitmentRequirement) {
        return recruitmentRequirementMapper.insertSelective(recruitmentRequirement);
    }
    
    public Integer updateRecruitmentRequirement(RecruitmentRequirement recruitmentRequirement) {
        return recruitmentRequirementMapper.updateByPrimaryKeySelective(recruitmentRequirement);
    }
    
    public Integer deleteRecruitmentRequirement(Integer id) {
        return recruitmentRequirementMapper.deleteByPrimaryKey(id);
    }
    
    public RecruitmentRequirement getRecruitmentRequirementById(Integer id) {
        return recruitmentRequirementMapper.selectByPrimaryKey(id);
    }
}
