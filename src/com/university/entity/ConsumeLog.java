package com.university.entity;

import java.math.BigDecimal;
import java.util.Date;

public class ConsumeLog {
    private long       consumeID;
    private String     cardNo;
    private BigDecimal amount;
    private String     item;
    private Date       payTime;

    public long getConsumeID() { return consumeID; }
    public void setConsumeID(long consumeID) { this.consumeID = consumeID; }

    public String getCardNo() { return cardNo; }
    public void setCardNo(String cardNo) { this.cardNo = cardNo; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public String getItem() { return item; }
    public void setItem(String item) { this.item = item; }

    public Date getPayTime() { return payTime; }
    public void setPayTime(Date payTime) { this.payTime = payTime; }
}
