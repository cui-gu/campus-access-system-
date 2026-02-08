package com.platform.model;

import java.util.List;
import com.platform.model.OperationLog;

public class LogManagementViewModel {
    private List<OperationLog> logList;
    private int totalCount;
    private int pageNum;
    private int pageSize;
    private int totalPages;
    private int startPage;
    private int endPage;
    private String userId;
    private String username;
    private String operationType;
    private String startTime;
    private String endTime;
    private String result;
    private String errorMessage;
    private String logTableHtml;
    private String paginationHtml;

    // 构造函数、getter和setter方法
    public LogManagementViewModel() {}

    // Getters and Setters
    public List<OperationLog> getLogList() { return logList; }
    public void setLogList(List<OperationLog> logList) { this.logList = logList; }

    public int getTotalCount() { return totalCount; }
    public void setTotalCount(int totalCount) { this.totalCount = totalCount; }

    public int getPageNum() { return pageNum; }
    public void setPageNum(int pageNum) { this.pageNum = pageNum; }

    public int getPageSize() { return pageSize; }
    public void setPageSize(int pageSize) { this.pageSize = pageSize; }

    public int getTotalPages() { return totalPages; }
    public void setTotalPages(int totalPages) { this.totalPages = totalPages; }

    public int getStartPage() { return startPage; }
    public void setStartPage(int startPage) { this.startPage = startPage; }

    public int getEndPage() { return endPage; }
    public void setEndPage(int endPage) { this.endPage = endPage; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getOperationType() { return operationType; }
    public void setOperationType(String operationType) { this.operationType = operationType; }

    public String getStartTime() { return startTime; }
    public void setStartTime(String startTime) { this.startTime = startTime; }

    public String getEndTime() { return endTime; }
    public void setEndTime(String endTime) { this.endTime = endTime; }

    public String getResult() { return result; }
    public void setResult(String result) { this.result = result; }

    // 修正的错误消息设置方法
    public String getErrorMessage() { return errorMessage; }
    public void setErrorMessage(String errorMessage) { this.errorMessage = errorMessage; }
    public String getLogTableHtml() { return logTableHtml; }
    public void setLogTableHtml(String logTableHtml) { this.logTableHtml = logTableHtml; }

    public String getPaginationHtml() { return paginationHtml; }
    public void setPaginationHtml(String paginationHtml) { this.paginationHtml = paginationHtml; }
}