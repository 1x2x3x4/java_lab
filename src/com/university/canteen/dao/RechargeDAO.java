package com.university.canteen.dao;

import java.math.BigDecimal;

/**
 * 充值相关 DAO
 */
public class RechargeDAO extends BasicDAO<Object> {
    /**
     * 给指定卡号充值：余额 += amount
     */
    public int updateBalance(String cardNo, BigDecimal amount) {
        String sql = "UPDATE Card SET Balance = Balance + ? WHERE CardNo = ?";
        return update(sql, amount, cardNo);
    }

    /**
     * 插入一条充值流水
     */
    public int insertLog(String cardNo, int adminID, BigDecimal amount) {
        String sql = "INSERT INTO RechargeLog(CardNo, AdminID, Amount) VALUES(?,?,?)";
        return update(sql, cardNo, adminID, amount);
    }
}
