package org.javaboy.vhr.model;

import java.util.Date;

public class RecruitmentRequirement {
    private Integer id;
    private Integer positionId;
    private Integer departmentId;
    private Integer requirementNumber;
    private String requirementDesc;
    private String expectedSalary;
    private Integer requirementStatus;
    private Date createTime;
    private Integer createBy;
    
    // 关联对象
    private Position position;
    private Department department;
    private Hr creator;
    
    // getter和setter方法
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getPositionId() {
        return positionId;
    }

    public void setPositionId(Integer positionId) {
        this.positionId = positionId;
    }

    public Integer getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(Integer departmentId) {
        this.departmentId = departmentId;
    }

    public Integer getRequirementNumber() {
        return requirementNumber;
    }

    public void setRequirementNumber(Integer requirementNumber) {
        this.requirementNumber = requirementNumber;
    }

    public String getRequirementDesc() {
        return requirementDesc;
    }

    public void setRequirementDesc(String requirementDesc) {
        this.requirementDesc = requirementDesc == null ? null : requirementDesc.trim();
    }

    public String getExpectedSalary() {
        return expectedSalary;
    }

    public void setExpectedSalary(String expectedSalary) {
        this.expectedSalary = expectedSalary == null ? null : expectedSalary.trim();
    }

    public Integer getRequirementStatus() {
        return requirementStatus;
    }

    public void setRequirementStatus(Integer requirementStatus) {
        this.requirementStatus = requirementStatus;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public Integer getCreateBy() {
        return createBy;
    }

    public void setCreateBy(Integer createBy) {
        this.createBy = createBy;
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public Hr getCreator() {
        return creator;
    }

    public void setCreator(Hr creator) {
        this.creator = creator;
    }
}
