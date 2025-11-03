package org.javaboy.vhr.service;

import org.javaboy.vhr.mapper.AppraiseMapper;
import org.javaboy.vhr.model.Appraise;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppraiseService {
    @Autowired
    AppraiseMapper appraiseMapper;
    
    public List<Appraise> getAllAppraises() {
        return appraiseMapper.getAllAppraises();
    }
    
    public List<Appraise> getAppraisesByEid(Integer eid) {
        return appraiseMapper.getAppraisesByEid(eid);
    }
    
    public Integer addAppraise(Appraise appraise) {
        return appraiseMapper.insertSelective(appraise);
    }
    
    public Integer updateAppraise(Appraise appraise) {
        return appraiseMapper.updateByPrimaryKeySelective(appraise);
    }
    
    public Integer deleteAppraise(Integer id) {
        return appraiseMapper.deleteByPrimaryKey(id);
    }
    
    public Appraise getAppraiseById(Integer id) {
        return appraiseMapper.selectByPrimaryKey(id);
    }
}
