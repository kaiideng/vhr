package org.javaboy.vhr.service;

import org.javaboy.vhr.mapper.TaskMapper;
import org.javaboy.vhr.model.Task;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class TaskService {
    @Autowired
    TaskMapper taskMapper;
    
    public List<Task> getAllTasks() {
        return taskMapper.getAllTasks();
    }
    
    public List<Task> getTasksByAssigneeId(Integer assigneeId) {
        return taskMapper.getTasksByAssigneeId(assigneeId);
    }
    
    public List<Task> getTasksByCreatorId(Integer creatorId) {
        return taskMapper.getTasksByCreatorId(creatorId);
    }
    
    public List<Task> getTasksByStatus(Integer status) {
        return taskMapper.getTasksByStatus(status);
    }
    
    public List<Task> getTasksByDateRange(Date startDate, Date endDate) {
        return taskMapper.getTasksByDateRange(startDate, endDate);
    }
    
    public Integer addTask(Task task) {
        return taskMapper.insertSelective(task);
    }
    
    public Integer updateTask(Task task) {
        return taskMapper.updateByPrimaryKeySelective(task);
    }
    
    public Integer deleteTask(Integer id) {
        return taskMapper.deleteByPrimaryKey(id);
    }
    
    public Task getTaskById(Integer id) {
        return taskMapper.selectByPrimaryKey(id);
    }
}
