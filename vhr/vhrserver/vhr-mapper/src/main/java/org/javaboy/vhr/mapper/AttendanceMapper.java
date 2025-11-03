package org.javaboy.vhr.mapper;

import org.javaboy.vhr.model.Attendance;

import java.util.Date;
import java.util.List;

public interface AttendanceMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(Attendance record);

    int insertSelective(Attendance record);

    Attendance selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(Attendance record);

    int updateByPrimaryKey(Attendance record);
    
    List<Attendance> getAttendanceByEidAndDateRange(Integer eid, Date startDate, Date endDate);
    
    List<Attendance> getAttendanceByDate(Date date);
    
    List<Attendance> getAttendanceByDepartmentIdAndDateRange(Integer departmentId, Date startDate, Date endDate);
}
