package org.javaboy.vhr.mapper;

import org.javaboy.vhr.model.RecruitmentRequirement;

import java.util.List;

public interface RecruitmentRequirementMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(RecruitmentRequirement record);

    int insertSelective(RecruitmentRequirement record);

    RecruitmentRequirement selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(RecruitmentRequirement record);

    int updateByPrimaryKey(RecruitmentRequirement record);
    
    List<RecruitmentRequirement> getAllRecruitmentRequirements();
    
    List<RecruitmentRequirement> getRecruitmentRequirementsByStatus(Integer status);
}
