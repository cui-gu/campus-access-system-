package com.platform.model;

import com.platform.model.OperationLog;

public class LogDetailViewModel {
    private OperationLog log;
    private String error;

    // 构造函数、getter和setter方法
    public LogDetailViewModel() {}

    public OperationLog getLog() {
        return log;
    }

    public void setLog(OperationLog log) {
        this.log = log;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }
}