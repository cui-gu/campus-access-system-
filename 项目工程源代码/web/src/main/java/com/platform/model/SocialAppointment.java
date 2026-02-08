package com.platform.model;

import java.io.Serializable;
import java.util.Date;

/**
 * 社会公众预约实体类
 * 用于封装社会公众预约的相关信息
 */
public class SocialAppointment implements Serializable {
    private static final long serialVersionUID = 1L;

    // 预约ID（主键）
    private String appointmentId;

    // 申请人姓名
    private String applicantName;

    // 申请人身份证号
    private String idCard;

    // 所在单位
    private String unit;

    // 联系电话
    private String phone;

    // 预约校区
    private String campus;

    // 预约日期
    private Date appointmentDate;

    // 进校时间
    private String entryTime;

    // 离校时间
    private String exitTime;

    // 申请日期
    private Date applyDate;

    // 审核状态（0:待审核，1:已通过，2:已拒绝）
    private Integer auditStatus=1;

    // 访客人数
    private Integer visitorCount;

    // 车辆信息（可选）
    private String vehicleInfo;

    //交通方式(可选)
    private String transport;



    // 无参构造函数
    public SocialAppointment() {
    }

    // 有参构造函数
    public SocialAppointment(String appointmentId, String applicantName, String idCard, String unit,
                             String phone, String campus, Date appointmentDate, String entryTime,
                             String exitTime, Date applyDate, Integer auditStatus, Integer visitorCount,
                             String transport, String vehicleInfo) {
        this.appointmentId = appointmentId;
        this.applicantName = applicantName;
        this.idCard = idCard;
        this.unit = unit;
        this.phone = phone;
        this.campus = campus;
        this.appointmentDate = appointmentDate;
        this.entryTime = entryTime;
        this.exitTime = exitTime;
        this.applyDate = applyDate;
        this.auditStatus = auditStatus;
        this.visitorCount = visitorCount;
        this.transport = transport;
        this.vehicleInfo = vehicleInfo;
    }

    // Getters and Setters
    public String getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(String appointmentId) {
        this.appointmentId = appointmentId;
    }

    public String getApplicantName() {
        return applicantName;
    }

    public void setApplicantName(String applicantName) {
        this.applicantName = applicantName;
    }

    public String getIdCard() {
        return idCard;
    }

    public void setIdCard(String idCard) {
        this.idCard = idCard;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getCampus() {
        return campus;
    }

    public void setCampus(String campus) {
        this.campus = campus;
    }

    public Date getAppointmentDate() {
        return appointmentDate;
    }

    public void setAppointmentDate(Date appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    public String getEntryTime() {
        return entryTime;
    }

    public void setEntryTime(String entryTime) {
        this.entryTime = entryTime;
    }

    public String getExitTime() {
        return exitTime;
    }

    public void setExitTime(String exitTime) {
        this.exitTime = exitTime;
    }

    public Date getApplyDate() {
        return applyDate;
    }

    public void setApplyDate(Date applyDate) {
        this.applyDate = applyDate;
    }

    public Integer getAuditStatus() {
        return auditStatus;
    }

    public void setAuditStatus(Integer auditStatus) {
        this.auditStatus = auditStatus;
    }


    public Integer getVisitorCount() {
        return visitorCount;
    }

    public void setVisitorCount(Integer visitorCount) {
        this.visitorCount = visitorCount;
    }

    public String getVehicleInfo() {
        return vehicleInfo;
    }

    public void setVehicleInfo(String vehicleInfo) {
        this.vehicleInfo = vehicleInfo;
    }

    public String getTransport() { return transport; }
    public void setTransport(String transport) { this.transport = transport; }

    // 重写toString方法
    @Override
    public String toString() {
        return "SocialAppointment{" +
                "appointmentId='" + appointmentId + '\'' +
                ", applicantName='" + applicantName + '\'' +
                ", idCard='" + idCard + '\'' +
                ", unit='" + unit + '\'' +
                ", phone='" + phone + '\'' +
                ", campus='" + campus + '\'' +
                ", appointmentDate=" + appointmentDate +
                ", entryTime='" + entryTime + '\'' +
                ", exitTime='" + exitTime + '\'' +
                ", applyDate=" + applyDate +
                ", auditStatus=" + auditStatus +
                ", visitorCount=" + visitorCount +
                ", transport=" + transport +
                ", vehicleInfo='" + vehicleInfo + '\'' +
                '}';
    }
}