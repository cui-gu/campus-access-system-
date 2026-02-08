package com.platform.model;

import java.util.Date;

public class OperationLog {
    private Long id;
    private String userId;
    private String username;
    private String operationType;
    private String operationContent;
    private String ipAddress;
    private String userAgent;
    private Date operationTime;
    private Long executionTime;
    private String result;
    private String errorMessage;

    // 无参构造函数
    public OperationLog() {}

    // 有参构造函数
    public OperationLog(Long id, String userId, String username, String operationType,
                        String operationContent, String ipAddress, String userAgent,
                        Date operationTime, Long executionTime, String result, String errorMessage) {
        this.id = id;
        this.userId = userId;
        this.username = username;
        this.operationType = operationType;
        this.operationContent = operationContent;
        this.ipAddress = ipAddress;
        this.userAgent = userAgent;
        this.operationTime = operationTime;
        this.executionTime = executionTime;
        this.result = result;
        this.errorMessage = errorMessage;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getOperationType() {
        return operationType;
    }

    public void setOperationType(String operationType) {
        this.operationType = operationType;
    }

    public String getOperationContent() {
        return operationContent;
    }

    public void setOperationContent(String operationContent) {
        this.operationContent = operationContent;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    public String getUserAgent() {
        return userAgent;
    }

    public void setUserAgent(String userAgent) {
        this.userAgent = userAgent;
    }

    public Date getOperationTime() {
        return operationTime;
    }

    public void setOperationTime(Date operationTime) {
        this.operationTime = operationTime;
    }

    public Long getExecutionTime() {
        return executionTime;
    }

    public void setExecutionTime(Long executionTime) {
        this.executionTime = executionTime;
    }

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    @Override
    public String toString() {
        return "OperationLog{" +
                "id=" + id +
                ", userId='" + userId + '\'' +
                ", username='" + username + '\'' +
                ", operationType='" + operationType + '\'' +
                ", operationContent='" + operationContent + '\'' +
                ", ipAddress='" + ipAddress + '\'' +
                ", userAgent='" + userAgent + '\'' +
                ", operationTime=" + operationTime +
                ", executionTime=" + executionTime +
                ", result='" + result + '\'' +
                ", errorMessage='" + errorMessage + '\'' +
                '}';
    }
}