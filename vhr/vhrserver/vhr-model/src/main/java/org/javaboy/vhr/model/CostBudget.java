package org.javaboy.vhr.model;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

public class CostBudget implements Serializable {
    private Integer id;
    private String type;
    private Integer targetId;
    private Integer year;
    private Integer month;
    private BigDecimal salaryBudget;
    private BigDecimal socialSecurityBudget;
    private BigDecimal trainingBudget;
    private BigDecimal totalBudget;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "Asia/Shanghai")
    private Date createTime;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "Asia/Shanghai")
    private Date updateTime;

    // getter and setter methods
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type == null ? null : type.trim();
    }

    public Integer getTargetId() {
        return targetId;
    }

    public void setTargetId(Integer targetId) {
        this.targetId = targetId;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public Integer getMonth() {
        return month;
    }

    public void setMonth(Integer month) {
        this.month = month;
    }

    public BigDecimal getSalaryBudget() {
        return salaryBudget;
    }

    public void setSalaryBudget(BigDecimal salaryBudget) {
        this.salaryBudget = salaryBudget;
    }

    public BigDecimal getSocialSecurityBudget() {
        return socialSecurityBudget;
    }

    public void setSocialSecurityBudget(BigDecimal socialSecurityBudget) {
        this.socialSecurityBudget = socialSecurityBudget;
    }

    public BigDecimal getTrainingBudget() {
        return trainingBudget;
    }

    public void setTrainingBudget(BigDecimal trainingBudget) {
        this.trainingBudget = trainingBudget;
    }

    public BigDecimal getTotalBudget() {
        return totalBudget;
    }

    public void setTotalBudget(BigDecimal totalBudget) {
        this.totalBudget = totalBudget;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public Date getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }

    @Override
    public String toString() {
        return "CostBudget{" +
                "id=" + id +
                ", type='" + type + '\'' +
                ", targetId=" + targetId +
                ", year=" + year +
                ", month=" + month +
                ", salaryBudget=" + salaryBudget +
                ", socialSecurityBudget=" + socialSecurityBudget +
                ", trainingBudget=" + trainingBudget +
                ", totalBudget=" + totalBudget +
                ", createTime=" + createTime +
                ", updateTime=" + updateTime +
                '}';
    }
}