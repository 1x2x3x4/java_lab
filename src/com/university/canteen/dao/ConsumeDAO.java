package com.university.canteen.dao;

import java.math.BigDecimal;

/**
 * 消费相关 DAO
 */
public class ConsumeDAO extends BasicDAO<Object> {
    /**
     * 查询当前余额
     */
    public BigDecimal queryBalance(String cardNo) {
        String sql = "SELECT Balance FROM Card WHERE CardNo = ?";
        Object result = queryScalar(sql, cardNo);
        if (result == null) {
            return null;
        }
        return (BigDecimal) result;
    }

    /**
     * 扣减余额
     */
    public int updateBalance(String cardNo, BigDecimal amount) {
        String sql = "UPDATE Card SET Balance = Balance - ? WHERE CardNo = ?";
        return update(sql, amount, cardNo);
    }

    /**
     * 插入消费流水
     */
    public int insertLog(String cardNo, BigDecimal amount, String item) {
        String sql = "INSERT INTO ConsumeLog(CardNo, Amount, Item) VALUES(?,?,?)";
        return update(sql, cardNo, amount, item);
    }
}
