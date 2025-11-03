package org.javaboy.vhr.mapper;

import org.javaboy.vhr.model.Candidate;

import java.util.List;

public interface CandidateMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(Candidate record);

    int insertSelective(Candidate record);

    Candidate selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(Candidate record);

    int updateByPrimaryKey(Candidate record);
    
    List<Candidate> getCandidatesByRecruitmentId(Integer recruitmentId);
    
    List<Candidate> getCandidatesByStatus(Integer status);
    
    List<Candidate> getAllCandidates();
}
