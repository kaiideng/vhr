package org.javaboy.vhr.mapper;

import org.javaboy.vhr.model.Task;

import java.util.Date;
import java.util.List;

public interface TaskMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(Task record);

    int insertSelective(Task record);

    Task selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(Task record);

    int updateByPrimaryKey(Task record);
    
    List<Task> getTasksByAssigneeId(Integer assigneeId);
    
    List<Task> getTasksByCreatorId(Integer creatorId);
    
    List<Task> getTasksByStatus(Integer status);
    
    List<Task> getTasksByDateRange(Date startDate, Date endDate);
    
    List<Task> getAllTasks();
}
