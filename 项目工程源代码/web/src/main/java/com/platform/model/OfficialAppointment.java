package com.platform.model;

import java.io.Serializable;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Date;

public class OfficialAppointment implements Serializable {
    private static final long serialVersionUID = 1L;

    private String appointmentId;      // 预约ID
    private String applicantName;      // 预约人姓名
    private String idCard;             // 身份证号
    private String unit;               // 所在单位
    private String phone;              // 联系电话
    private String campus;             // 预约校区
    private Timestamp appointmentDate; // 预约日期
    private String entryTime;          // 进校时间
    private String exitTime;           // 离校时间
    private Timestamp applyDate;       // 申请日期
    private int auditStatus;           // 审核状态(0:待审核,1:已通过,2:已拒绝)
    private int visitorCount;          // 访客人数
    private String vehicleInfo;        // 车辆信息
    private String transport;          // 交通方式
    private String officialDepartment; // 公务访问部门
    private String officialHost;       // 公务访问接待人
    private String officialReason;     // 来访事由

    // 无参构造方法
    public OfficialAppointment() {}

    // 全参构造方法
    public OfficialAppointment(String appointmentId, String applicantName, String idCard,
                               String unit, String phone, String campus,
                               Timestamp appointmentDate, String entryTime, String exitTime,
                               Timestamp applyDate, int auditStatus,
                               int visitorCount, String vehicleInfo,String transport,
                               String officialDepartment, String officialHost,
                               String officialReason) {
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
        this.vehicleInfo = vehicleInfo;
        this.transport = transport;
        this.officialDepartment = officialDepartment;
        this.officialHost = officialHost;
        this.officialReason = officialReason;
    }

    // Getters and Setters
    public String getAppointmentId() { return appointmentId; }
    public void setAppointmentId(String appointmentId) { this.appointmentId = appointmentId; }

    public String getApplicantName() { return applicantName; }
    public void setApplicantName(String applicantName) { this.applicantName = applicantName; }

    public String getIdCard() { return idCard; }
    public void setIdCard(String idCard) { this.idCard = idCard; }

    public String getUnit() { return unit; }
    public void setUnit(String unit) { this.unit = unit; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getCampus() { return campus; }
    public void setCampus(String campus) { this.campus = campus; }

    public Timestamp getAppointmentDate() { return appointmentDate; }
    public void setAppointmentDate(Timestamp appointmentDate) { this.appointmentDate = appointmentDate; }

    public String getEntryTime() { return entryTime; }
    public void setEntryTime(String entryTime) { this.entryTime = entryTime; }

    public String getExitTime() { return exitTime; }
    public void setExitTime(String exitTime) { this.exitTime = exitTime; }

    public Timestamp getApplyDate() { return applyDate; }
    public void setApplyDate(Timestamp applyDate) { this.applyDate = applyDate; }

    public int getAuditStatus() { return auditStatus; }
    public void setAuditStatus(int auditStatus) { this.auditStatus = auditStatus; }

    public int getVisitorCount() { return visitorCount; }
    public void setVisitorCount(int visitorCount) { this.visitorCount = visitorCount; }

    public String getVehicleInfo() { return vehicleInfo; }
    public void setVehicleInfo(String vehicleInfo) { this.vehicleInfo = vehicleInfo; }

    public String getTransport() { return transport; }
    public void setTransport(String transport) { this.transport = transport; }

    public String getOfficialDepartment() { return officialDepartment; }
    public void setOfficialDepartment(String officialDepartment) { this.officialDepartment = officialDepartment; }

    public String getOfficialHost() { return officialHost; }
    public void setOfficialHost(String officialHost) { this.officialHost = officialHost; }

    public String getOfficialReason() { return officialReason; }
    public void setOfficialReason(String officialReason) { this.officialReason = officialReason; }

    // 辅助方法：获取格式化的申请日期
    public String getApplyDateStr() {
        return formatDate(applyDate);
    }

    // 辅助方法：获取格式化的预约日期
    public String getAppointmentDateStr() {
        return formatDate(appointmentDate);
    }

    // 辅助方法：获取审核状态文本
    public String getStatusText() {
        switch (auditStatus) {
            case 0: return "待审核";
            case 1: return "已通过";
            case 2: return "已拒绝";
            default: return "未知状态";
        }
    }

    // 私有方法：格式化日期
    private String formatDate(Timestamp timestamp) {
        if (timestamp == null) {
            return "";
        }
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        return sdf.format(new Date(timestamp.getTime()));
    }
}