package com.university.entity;

import java.util.Date;

public class LossReportLog {
    private long   reportID;
    private String cardNo;
    private int    adminID;
    private String adminName;
    private String reportType;
    private String newCardNo;
    private Date   reportTime;

    // —— getters & setters ——
    public long getReportID() { return reportID; }
    public void setReportID(long reportID) { this.reportID = reportID; }

    public String getCardNo() { return cardNo; }
    public void setCardNo(String cardNo) { this.cardNo = cardNo; }

    public int getAdminID() { return adminID; }
    public void setAdminID(int adminID) { this.adminID = adminID; }

    public String getAdminName() { return adminName; }
    public void setAdminName(String adminName) { this.adminName = adminName; }

    public String getReportType() { return reportType; }
    public void setReportType(String reportType) { this.reportType = reportType; }

    public String getNewCardNo() { return newCardNo; }
    public void setNewCardNo(String newCardNo) { this.newCardNo = newCardNo; }

    public Date getReportTime() { return reportTime; }
    public void setReportTime(Date reportTime) { this.reportTime = reportTime; }
}
