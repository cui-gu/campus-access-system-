package com.user.model;

import java.util.Date;

public class SocialUser {
    private int id;
    private String name;
    private String idCard;
    private String phone;
    private String auditStatus;
    private int visitorCount;
    private Date appointmentDate;
    private String qrCodeBase64;
    private boolean valid;

    public SocialUser() {}

    public SocialUser(String name, String idCard, String phone, String auditStatus, int visitorCount) {
        this.name = name;
        this.idCard = idCard;
        this.phone = phone;
        this.auditStatus = auditStatus;
        this.visitorCount = visitorCount;
    }

    public SocialUser(String name, String idCard, String phone, String auditStatus, int visitorCount, Date appointmentDate) {
        this(name, idCard, phone, auditStatus, visitorCount);
        this.appointmentDate = appointmentDate;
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

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAuditStatus() {
        return auditStatus;
    }

    public void setAuditStatus(String auditStatus) {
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

    public String getQrCodeBase64() { return qrCodeBase64; }

    public void setQrCodeBase64(String qrCodeBase64) { this.qrCodeBase64 = qrCodeBase64; }

    public boolean isValid() { return valid; }

    public void setValid(boolean valid) { this.valid = valid; }
}