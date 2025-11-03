package org.javaboy.vhr.model;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

public class CostRecord implements Serializable {
    private Integer id;
    private Integer employeeId;
    private Integer year;
    private Integer month;
    private BigDecimal salaryAmount;
    private BigDecimal socialSecurityAmount;
    private BigDecimal trainingAmount;
    private BigDecimal totalAmount;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "Asia/Shanghai")
    private Date createTime;

    // getter and setter methods
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Integer employeeId) {
        this.employeeId = employeeId;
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

    public BigDecimal getSalaryAmount() {
        return salaryAmount;
    }

    public void setSalaryAmount(BigDecimal salaryAmount) {
        this.salaryAmount = salaryAmount;
    }

    public BigDecimal getSocialSecurityAmount() {
        return socialSecurityAmount;
    }

    public void setSocialSecurityAmount(BigDecimal socialSecurityAmount) {
        this.socialSecurityAmount = socialSecurityAmount;
    }

    public BigDecimal getTrainingAmount() {
        return trainingAmount;
    }

    public void setTrainingAmount(BigDecimal trainingAmount) {
        this.trainingAmount = trainingAmount;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    @Override
    public String toString() {
        return "CostRecord{" +
                "id=" + id +
                ", employeeId=" + employeeId +
                ", year=" + year +
                ", month=" + month +
                ", salaryAmount=" + salaryAmount +
                ", socialSecurityAmount=" + socialSecurityAmount +
                ", trainingAmount=" + trainingAmount +
                ", totalAmount=" + totalAmount +
                ", createTime=" + createTime +
                '}';
    }
}