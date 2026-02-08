package com.platform.model;

import java.util.List;

public class BlacklistViewModel {
    private List<Blacklist> blacklistList;  // 使用与实体类一致的名称
    private int totalCount;
    private int pageNum;
    private int pageSize;
    private int totalPages;
    private int startPage;
    private int endPage;
    private String userId;
    private String userName;
    private String reasonKeyword;
    private String startDate;
    private String endDate;
    private String errorMessage;
    private String blacklistTableHtml;
    private String paginationHtml;

    // Getter和Setter方法
    public List<Blacklist> getBlacklistList() {
        return blacklistList;
    }

    public void setBlacklistList(List<Blacklist> blacklistList) {
        this.blacklistList = blacklistList;
    }

    public int getTotalCount() {
        return totalCount;
    }

    public void setTotalCount(int totalCount) {
        this.totalCount = totalCount;
    }

    public int getPageNum() {
        return pageNum;
    }

    public void setPageNum(int pageNum) {
        this.pageNum = pageNum;
    }

    public int getPageSize() {
        return pageSize;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }

    public int getTotalPages() {
        return totalPages;
    }

    public void setTotalPages(int totalPages) {
        this.totalPages = totalPages;
    }

    public int getStartPage() {
        return startPage;
    }

    public void setStartPage(int startPage) {
        this.startPage = startPage;
    }

    public int getEndPage() {
        return endPage;
    }

    public void setEndPage(int endPage) {
        this.endPage = endPage;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getReasonKeyword() {
        return reasonKeyword;
    }

    public void setReasonKeyword(String reasonKeyword) {
        this.reasonKeyword = reasonKeyword;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public String getBlacklistTableHtml() {
        return blacklistTableHtml;
    }

    public void setBlacklistTableHtml(String blacklistTableHtml) {
        this.blacklistTableHtml = blacklistTableHtml;
    }

    public String getPaginationHtml() {
        return paginationHtml;
    }

    public void setPaginationHtml(String paginationHtml) {
        this.paginationHtml = paginationHtml;
    }
}