package com.university.entity;

import java.math.BigDecimal;
import java.util.Date;

public class RechargeLog {
    private long   rechargeID;
    private String cardNo;
    private int    adminID;
    private String adminName;    // 额外映射管理员登录名
    private BigDecimal amount;
    private Date   rechargeTime;

    // —— getters & setters ——
    public long getRechargeID() { return rechargeID; }
    public void setRechargeID(long rechargeID) { this.rechargeID = rechargeID; }

    public String getCardNo() { return cardNo; }
    public void setCardNo(String cardNo) { this.cardNo = cardNo; }

    public int getAdminID() { return adminID; }
    public void setAdminID(int adminID) { this.adminID = adminID; }

    public String getAdminName() { return adminName; }
    public void setAdminName(String adminName) { this.adminName = adminName; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public Date getRechargeTime() { return rechargeTime; }
    public void setRechargeTime(Date rechargeTime) { this.rechargeTime = rechargeTime; }
}
