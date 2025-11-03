package org.javaboy.vhr.model;

import java.io.Serializable;
import java.math.BigDecimal;

public class CostSummary implements Serializable {
    private Integer departmentId;
    private Integer positionId;
    private Integer year;
    private Integer month;
    private BigDecimal totalSalary;
    private BigDecimal totalSocialSecurity;
    private BigDecimal totalTraining;
    private BigDecimal totalCost;

    // getter and setter methods
    public Integer getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(Integer departmentId) {
        this.departmentId = departmentId;
    }

    public Integer getPositionId() {
        return positionId;
    }

    public void setPositionId(Integer positionId) {
        this.positionId = positionId;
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

    public BigDecimal getTotalSalary() {
        return totalSalary;
    }

    public void setTotalSalary(BigDecimal totalSalary) {
        this.totalSalary = totalSalary;
    }

    public BigDecimal getTotalSocialSecurity() {
        return totalSocialSecurity;
    }

    public void setTotalSocialSecurity(BigDecimal totalSocialSecurity) {
        this.totalSocialSecurity = totalSocialSecurity;
    }

    public BigDecimal getTotalTraining() {
        return totalTraining;
    }

    public void setTotalTraining(BigDecimal totalTraining) {
        this.totalTraining = totalTraining;
    }

    public BigDecimal getTotalCost() {
        return totalCost;
    }

    public void setTotalCost(BigDecimal totalCost) {
        this.totalCost = totalCost;
    }

    @Override
    public String toString() {
        return "CostSummary{" +
                "departmentId=" + departmentId +
                ", positionId=" + positionId +
                ", year=" + year +
                ", month=" + month +
                ", totalSalary=" + totalSalary +
                ", totalSocialSecurity=" + totalSocialSecurity +
                ", totalTraining=" + totalTraining +
                ", totalCost=" + totalCost +
                '}';
    }
}