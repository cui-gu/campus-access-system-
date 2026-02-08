package com.user.model;

import java.util.Date;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.io.Serializable;

public class OfficialAppointment {
    private String appointmentId;
    private String applicantName;
    private String idCard;
    private String unit;
    private String phone;
    private String campus;
    private Date appointmentDate;
    private String entryTime;
    private String exitTime;
    private Date applyDate;
    private Integer auditStatus;
    private Integer visitorCount;
    private String vehicleInfo;
    private String officialDepartment;
    private String officialHost;
    private String officialReason;
    private String transport;
    private String hostPhone;

    public OfficialAppointment() {}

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

    public String getOfficialDepartment() {
        return officialDepartment;
    }

    public void setOfficialDepartment(String officialDepartment) {
        this.officialDepartment = officialDepartment;
    }

    public String getOfficialHost() {
        return officialHost;
    }

    public void setOfficialHost(String officialHost) {
        this.officialHost = officialHost;
    }

    public String getOfficialReason() {
        return officialReason;
    }

    public void setOfficialReason(String officialReason) {
        this.officialReason = officialReason;
    }

    public String getTransport() {
        return transport;
    }

    public void setTransport(String transport) {
        this.transport = transport;
    }

    public String getHostPhone() {
        return hostPhone;
    }

    public void setHostPhone(String hostPhone) {
        this.hostPhone = hostPhone;
    }

    public String getApplyDateStr() {
        return formatDate((Timestamp) applyDate);
    }

    public String getAppointmentDateStr() {
        return formatDate((Timestamp) appointmentDate);
    }

    public String getStatusText() {
        switch (auditStatus) {
            case 0: return "待审核";
            case 1: return "已通过";
            case 2: return "已拒绝";
            default: return "未知状态";
        }
    }

    private String formatDate(Timestamp timestamp) {
        if (timestamp == null) {
            return "";
        }
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        return sdf.format(new Date(timestamp.getTime()));
    }
}