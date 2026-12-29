package com.yangjiaming.charitable.pojo;


import lombok.*;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Date;


@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class Donation implements Serializable {


    private long donationId;


    private String applicationName;


    private String applicationTelephone;

    private Date applicationTime;


    private String applicationArea;

    private String applicationType;

    private String applicationTypeJson;

    private String applicationRemark;

    private String applicationAnonymous;

    private String applicationGoodsName;

    private String applicationStatus;

    public long getDonationId() {
        return donationId;
    }

    public void setDonationId(long donationId) {
        this.donationId = donationId;
    }

    public String getApplicationName() {
        return applicationName;
    }

    public void setApplicationName(String applicationName) {
        this.applicationName = applicationName;
    }

    public String getApplicationTelephone() {
        return applicationTelephone;
    }

    public void setApplicationTelephone(String applicationTelephone) {
        this.applicationTelephone = applicationTelephone;
    }

    public Date getApplicationTime() {
        return applicationTime;
    }

    public void setApplicationTime(Date applicationTime) {
        this.applicationTime = applicationTime;
    }

    public String getApplicationArea() {
        return applicationArea;
    }

    public void setApplicationArea(String applicationArea) {
        this.applicationArea = applicationArea;
    }

    public String getApplicationType() {
        return applicationType;
    }

    public void setApplicationType(String applicationType) {
        this.applicationType = applicationType;
    }

    public String getApplicationTypeJson() {
        return applicationTypeJson;
    }

    public void setApplicationTypeJson(String applicationTypeJson) {
        this.applicationTypeJson = applicationTypeJson;
    }

    public String getApplicationRemark() {
        return applicationRemark;
    }

    public void setApplicationRemark(String applicationRemark) {
        this.applicationRemark = applicationRemark;
    }

    public String getApplicationAnonymous() {
        return applicationAnonymous;
    }

    public void setApplicationAnonymous(String applicationAnonymous) {
        this.applicationAnonymous = applicationAnonymous;
    }

    public String getApplicationGoodsName() {
        return applicationGoodsName;
    }

    public void setApplicationGoodsName(String applicationGoodsName) {
        this.applicationGoodsName = applicationGoodsName;
    }

    public String getApplicationStatus() {
        return applicationStatus;
    }

    public void setApplicationStatus(String applicationStatus) {
        this.applicationStatus = applicationStatus;
    }
}
