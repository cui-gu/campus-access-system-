package com.platform.model;

public class BlacklistStatistics {
    private int totalCount;         // 黑名单总数
    private int todayIncrease;      // 今日新增数量
    private String topReason;       // 主要拉黑原因
    private double topReasonPercent; // 主要原因占比(%)

    // 构造函数、getter和setter
    public BlacklistStatistics() {}

    public int getTotalCount() {
        return totalCount;
    }

    public void setTotalCount(int totalCount) {
        this.totalCount = totalCount;
    }

    public int getTodayIncrease() {
        return todayIncrease;
    }

    public void setTodayIncrease(int todayIncrease) {
        this.todayIncrease = todayIncrease;
    }

    public String getTopReason() {
        return topReason;
    }

    public void setTopReason(String topReason) {
        this.topReason = topReason;
    }

    public double getTopReasonPercent() {
        return topReasonPercent;
    }

    public void setTopReasonPercent(double topReasonPercent) {
        this.topReasonPercent = topReasonPercent;
    }
}