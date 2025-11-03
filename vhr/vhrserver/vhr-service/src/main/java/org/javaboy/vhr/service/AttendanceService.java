package org.javaboy.vhr.service;

import org.javaboy.vhr.mapper.AttendanceMapper;
import org.javaboy.vhr.model.Attendance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class AttendanceService {
    @Autowired
    AttendanceMapper attendanceMapper;
    
    public List<Attendance> getAttendanceByEidAndDateRange(Integer eid, Date startDate, Date endDate) {
        return attendanceMapper.getAttendanceByEidAndDateRange(eid, startDate, endDate);
    }
    
    public List<Attendance> getAttendanceByDate(Date date) {
        return attendanceMapper.getAttendanceByDate(date);
    }
    
    public List<Attendance> getAttendanceByDepartmentIdAndDateRange(Integer departmentId, Date startDate, Date endDate) {
        return attendanceMapper.getAttendanceByDepartmentIdAndDateRange(departmentId, startDate, endDate);
    }
    
    public Integer addAttendance(Attendance attendance) {
        return attendanceMapper.insertSelective(attendance);
    }
    
    public Integer updateAttendance(Attendance attendance) {
        return attendanceMapper.updateByPrimaryKeySelective(attendance);
    }
    
    public Integer deleteAttendance(Integer id) {
        return attendanceMapper.deleteByPrimaryKey(id);
    }
    
    public Attendance getAttendanceById(Integer id) {
        return attendanceMapper.selectByPrimaryKey(id);
    }
}
