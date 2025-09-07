package com.university.canteen.dao;

import java.math.BigDecimal;

public class CardDAO extends BasicDAO<Object> {
    /** 插入新卡（余额固定0，状态“正常”） */
    public int insert(String cardNo, int studentID) {
        String sql = "INSERT INTO Card(CardNo, StudentID, Balance, Status) "
                + "VALUES(?, ?, 0.00, '正常')";
        return update(sql, cardNo, studentID);
    }

    /** 更新卡状态 */
    public int updateStatus(String cardNo, String status) {
        String sql = "UPDATE Card SET Status = ? WHERE CardNo = ?";
        return update(sql, status, cardNo);
    }

    /** 判断卡号是否已存在 */
    public boolean exists(String cardNo) {
        String sql = "SELECT COUNT(*) FROM Card WHERE CardNo = ?";
        Object cnt = queryScalar(sql, cardNo);
        // ScalarHandler 会返回 Long
        return ((Number) cnt).longValue() > 0;
    }
    /**
     * 查询卡状态
     * @param cardNo 卡号
     * @return 返回 Status 字段，比如 "正常"、"挂失"、"作废"，若卡不存在返回 null
     */
    public String getStatus(String cardNo) {
        String sql = "SELECT Status FROM Card WHERE CardNo = ?";
        Object result = queryScalar(sql, cardNo);
        return result == null ? null : result.toString();
    }

    /**
     * 判断卡是否可用（状态为 “正常”）
     * @param cardNo 卡号
     * @return true=正常，false=挂失/作废/不存在
     */
    public boolean isActive(String cardNo) {
        String status = getStatus(cardNo);
        return "正常".equals(status);
    }
    /**
     * —— 新增方法 ——
     * 为指定卡号**设置**余额（覆盖原余额）
     * @param cardNo  卡号
     * @param balance 要写入的新余额
     * @return 受影响行数
     */
    public int setBalance(String cardNo, BigDecimal balance) {
        String sql = "UPDATE Card SET Balance = ? WHERE CardNo = ?";
        return update(sql, balance, cardNo);
    }
}
