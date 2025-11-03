package org.javaboy.vhr.service;

import org.javaboy.vhr.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;

@Service
public class RiskAnalysisService {
    @Autowired
    EmployeeService employeeService;
    @Autowired
    AttendanceService attendanceService;
    @Autowired
    TaskService taskService;
    @Autowired
    AppraiseService appraiseService;
    @Autowired
    RiskWarningService riskWarningService;
    
    // 核心员工标识：职位级别为1-3级，或者工资高于10000元
    private static final int[] CORE_POSITION_LEVELS = {1, 2, 3};
    private static final double CORE_EMPLOYEE_SALARY_THRESHOLD = 10000.0;
    
    // 考勤风险规则：连续3天迟到或旷工
    private static final int ATTENDANCE_RISK_DAYS = 3;
    
    // 任务风险规则：连续2个任务未完成或评分低于60分
    private static final int TASK_RISK_COUNT = 2;
    private static final int TASK_RISK_SCORE = 60;
    
    // 绩效风险规则：连续2个季度绩效评估为不合格
    private static final int PERFORMANCE_RISK_COUNT = 2;
    private static final String PERFORMANCE_RISK_RESULT = "不合格";
    
    /**
     * 定期分析员工风险
     * 每天凌晨2点执行
     */
    @Scheduled(cron = "0 0 2 * * ?")
    public void analyzeEmployeeRisk() {
        // 获取所有在职员工
        List<Employee> employees = employeeService.getEmployeeByPage(null, null, null, null).getData();
        
        for (Employee employee : employees) {
            analyzeAttendanceRisk(employee);
            analyzeTaskRisk(employee);
            analyzePerformanceRisk(employee);
            analyzeCoreEmployeeRisk(employee);
        }
    }
    
    /**
     * 分析考勤风险
     */
    private void analyzeAttendanceRisk(Employee employee) {
        Date endDate = new Date();
        Date startDate = new Date(endDate.getTime() - TimeUnit.DAYS.toMillis(ATTENDANCE_RISK_DAYS));
        
        List<Attendance> attendanceList = attendanceService.getAttendanceByEidAndDateRange(
            employee.getId(), startDate, endDate);
        
        int lateOrAbsentCount = 0;
        for (Attendance attendance : attendanceList) {
            // 假设状态1为迟到，2为旷工
            if (attendance.getAttendanceStatus() == 1 || attendance.getAttendanceStatus() == 2) {
                lateOrAbsentCount++;
            }
        }
        
        if (lateOrAbsentCount >= ATTENDANCE_RISK_DAYS) {
            createRiskWarning(employee.getId(), 1, "高", 
                "连续" + ATTENDANCE_RISK_DAYS + "天迟到或旷工");
        }
    }
    
    /**
     * 分析任务风险
     */
    private void analyzeTaskRisk(Employee employee) {
        // 获取最近的TASK_RISK_COUNT个任务
        List<Task> taskList = taskService.getTasksByAssigneeId(employee.getId());
        
        int uncompletedOrLowScoreCount = 0;
        for (int i = 0; i < Math.min(taskList.size(), TASK_RISK_COUNT); i++) {
            Task task = taskList.get(i);
            // 假设状态0为未完成，1为已完成
            if (task.getTaskStatus() == 0 || 
                (task.getScore() != null && task.getScore() < TASK_RISK_SCORE)) {
                uncompletedOrLowScoreCount++;
            }
        }
        
        if (uncompletedOrLowScoreCount >= TASK_RISK_COUNT) {
            createRiskWarning(employee.getId(), 2, "中", 
                "连续" + TASK_RISK_COUNT + "个任务未完成或评分低于" + TASK_RISK_SCORE + "分");
        }
    }
    
    /**
     * 分析绩效风险
     */
    private void analyzePerformanceRisk(Employee employee) {
        // 获取最近的PERFORMANCE_RISK_COUNT个绩效评估
        List<Appraise> appraiseList = appraiseService.getAppraisesByEid(employee.getId());
        
        int poorPerformanceCount = 0;
        for (int i = 0; i < Math.min(appraiseList.size(), PERFORMANCE_RISK_COUNT); i++) {
            Appraise appraise = appraiseList.get(i);
            if (PERFORMANCE_RISK_RESULT.equals(appraise.getAppresult())) {
                poorPerformanceCount++;
            }
        }
        
        if (poorPerformanceCount >= PERFORMANCE_RISK_COUNT) {
            createRiskWarning(employee.getId(), 3, "高", 
                "连续" + PERFORMANCE_RISK_COUNT + "个季度绩效评估不合格");
        }
    }
    
    /**
     * 分析核心员工风险
     */
    private void analyzeCoreEmployeeRisk(Employee employee) {
        // 检查是否为核心员工
        boolean isCoreEmployee = false;
        
        // 检查职位级别
        if (employee.getJobLevel() != null && 
            contains(CORE_POSITION_LEVELS, employee.getJobLevel().getId())) {
            isCoreEmployee = true;
        }
        
        // 检查工资
        if (!isCoreEmployee && employee.getSalary() != null && 
            employee.getSalary().getAllSalary() >= CORE_EMPLOYEE_SALARY_THRESHOLD) {
            isCoreEmployee = true;
        }
        
        if (isCoreEmployee) {
            // 检查最近是否有异动记录或绩效下滑
            // 这里可以根据实际需求添加更多逻辑
            createRiskWarning(employee.getId(), 4, "中", 
                "核心员工异动或绩效下滑风险");
        }
    }
    
    /**
     * 创建风险预警
     */
    private void createRiskWarning(Integer eid, Integer warningType, 
                                  String warningLevel, String warningContent) {
        // 检查是否已有相同类型的未处理预警
        List<RiskWarning> existingWarnings = riskWarningService.getRiskWarningsByEid(eid);
        for (RiskWarning warning : existingWarnings) {
            if (warning.getWarningType().equals(warningType) && 
                warning.getProcessed().equals(0)) {
                // 已有未处理的相同类型预警，不重复创建
                return;
            }
        }
        
        RiskWarning riskWarning = new RiskWarning();
        riskWarning.setEid(eid);
        riskWarning.setWarningType(warningType);
        riskWarning.setWarningLevel(warningLevel);
        riskWarning.setWarningContent(warningContent);
        riskWarning.setCreateTime(new Date());
        riskWarning.setProcessed(0);
        
        riskWarningService.addRiskWarning(riskWarning);
    }
    
    /**
     * 辅助方法：检查数组是否包含某个元素
     */
    private boolean contains(int[] array, int value) {
        for (int i : array) {
            if (i == value) {
                return true;
            }
        }
        return false;
    }
}
