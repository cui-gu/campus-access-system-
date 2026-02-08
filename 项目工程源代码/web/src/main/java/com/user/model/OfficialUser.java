package com.user.model;

import java.util.Date;

public class OfficialUser {
    private int id;
    private String name;
    private String idCard;
    private String phone;
    private int auditStatus;
    private int visitorCount;
    private Date appointmentDate;
    private String officialHost;
    private String hostPhone;
    private String qrCodeBase64;
    private boolean valid;

    public OfficialUser() {}

    public OfficialUser(String name, String idCard, String phone, int auditStatus, int visitorCount) {
        this.name = name;
        this.idCard = idCard;
        this.phone = phone;
        this.auditStatus = auditStatus;
        this.visitorCount = visitorCount;
    }

    public OfficialUser(String name, String idCard, String phone, int auditStatus,
                        int visitorCount, Date appointmentDate, String officialHost, String hostPhone) {
        this(name, idCard, phone, auditStatus, visitorCount);
        this.appointmentDate = appointmentDate;
        this.officialHost = officialHost;
        this.hostPhone = hostPhone;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getIdCard() {
        return idCard;
    }

    public void setIdCard(String idCard) {
        this.idCard = idCard;
    }

    public String getQrCodeBase64() { return qrCodeBase64; }

    public void setQrCodeBase64(String qrCodeBase64) { this.qrCodeBase64 = qrCodeBase64; }
    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public int getAuditStatus() {
        return auditStatus;
    }

    public void setAuditStatus(int auditStatus) {
        this.auditStatus = auditStatus;
    }

    public int getVisitorCount() {
        return visitorCount;
    }

    public void setVisitorCount(int visitorCount) {
        this.visitorCount = visitorCount;
    }

    public Date getAppointmentDate() {
        return appointmentDate;
    }

    public void setAppointmentDate(Date appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    public String getOfficialHost() {
        return officialHost;
    }

    public void setOfficialHost(String officialHost) {
        this.officialHost = officialHost;
    }

    public String getHostPhone() {
        return hostPhone;
    }

    public void setHostPhone(String hostPhone) {
        this.hostPhone = hostPhone;
    }

    public boolean isValid() { return valid; }

    public void setValid(boolean valid) { this.valid = valid; }
}
