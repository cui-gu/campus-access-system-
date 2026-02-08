package com.platform.model;

import java.io.Serializable;

public class Companion implements Serializable {
    private static final long serialVersionUID = 1L;

    private Integer id;                // 主键ID
    private String appointmentId;      // 关联的预约ID
    private String name;               // 姓名
    private String idCard;             // 身份证号
    private String phone;              // 联系电话

    // 无参构造方法
    public Companion() {}

    // 带参构造方法
    public Companion(String appointmentId, String name, String idCard, String phone) {
        this.appointmentId = appointmentId;
        this.name = name;
        this.idCard = idCard;
        this.phone = phone;
    }

    // 带所有参数的构造方法
    public Companion(Integer id, String appointmentId, String name, String idCard, String phone) {
        this.id = id;
        this.appointmentId = appointmentId;
        this.name = name;
        this.idCard = idCard;
        this.phone = phone;
    }

    // Getter和Setter方法
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(String appointmentId) {
        this.appointmentId = appointmentId;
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

    // toString方法，用于调试和日志
    @Override
    public String toString() {
        return "Companion{" +
                "id=" + id +
                ", appointmentId='" + appointmentId + '\'' +
                ", name='" + name + '\'' +
                ", idCard='" + idCard + '\'' +
                ", phone='" + phone + '\'' +
                '}';
    }
}