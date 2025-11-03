package org.javaboy.vhr.service;

import org.javaboy.vhr.mapper.CandidateMapper;
import org.javaboy.vhr.model.Candidate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CandidateService {
    @Autowired
    CandidateMapper candidateMapper;
    
    public List<Candidate> getAllCandidates() {
        return candidateMapper.getAllCandidates();
    }
    
    public List<Candidate> getCandidatesByRecruitmentId(Integer recruitmentId) {
        return candidateMapper.getCandidatesByRecruitmentId(recruitmentId);
    }
    
    public List<Candidate> getCandidatesByStatus(Integer status) {
        return candidateMapper.getCandidatesByStatus(status);
    }
    
    public Integer addCandidate(Candidate candidate) {
        return candidateMapper.insertSelective(candidate);
    }
    
    public Integer updateCandidate(Candidate candidate) {
        return candidateMapper.updateByPrimaryKeySelective(candidate);
    }
    
    public Integer deleteCandidate(Integer id) {
        return candidateMapper.deleteByPrimaryKey(id);
    }
    
    public Candidate getCandidateById(Integer id) {
        return candidateMapper.selectByPrimaryKey(id);
    }
}
