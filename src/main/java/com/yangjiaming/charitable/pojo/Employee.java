package com.yangjiaming.charitable.pojo;


import lombok.*;

import java.util.Date;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class Employee {


    private Long employeeId;

    private String employeeName;


    private String employeeAddress;

    private String employeeSchool;


    private Date employeeBirth;

    private String employeeWork;

    private String employeeEducation;

    private String employeeTelephone;

    private Long userId;

    private String employeeBirthStr;


    public String getEmployeeBirthStr() {
        return employeeBirthStr;
    }

    public void setEmployeeBirthStr(String employeeBirthStr) {
        this.employeeBirthStr = employeeBirthStr;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getEmployeeAddress() {
        return employeeAddress;
    }

    public void setEmployeeAddress(String employeeAddress) {
        this.employeeAddress = employeeAddress;
    }

    public String getEmployeeSchool() {
        return employeeSchool;
    }

    public void setEmployeeSchool(String employeeSchool) {
        this.employeeSchool = employeeSchool;
    }

    public Date getEmployeeBirth() {
        return employeeBirth;
    }

    public void setEmployeeBirth(Date employeeBirth) {
        this.employeeBirth = employeeBirth;
    }

    public String getEmployeeWork() {
        return employeeWork;
    }

    public void setEmployeeWork(String employeeWork) {
        this.employeeWork = employeeWork;
    }

    public String getEmployeeEducation() {
        return employeeEducation;
    }

    public void setEmployeeEducation(String employeeEducation) {
        this.employeeEducation = employeeEducation;
    }

    public String getEmployeeTelephone() {
        return employeeTelephone;
    }

    public void setEmployeeTelephone(String employeeTelephone) {
        this.employeeTelephone = employeeTelephone;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "employeeId=" + employeeId +
                ", employeeName='" + employeeName + '\'' +
                ", employeeAddress='" + employeeAddress + '\'' +
                ", employeeSchool='" + employeeSchool + '\'' +
                ", employeeBirth=" + employeeBirth +
                ", employeeWork='" + employeeWork + '\'' +
                ", employeeEducation='" + employeeEducation + '\'' +
                ", employeeTelephone='" + employeeTelephone + '\'' +
                ", userId=" + userId +
                '}';
    }
}
