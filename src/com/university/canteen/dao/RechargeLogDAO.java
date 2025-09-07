package com.university.canteen.dao;

import com.university.entity.RechargeLog;

import java.util.List;

public class RechargeLogDAO extends BasicDAO<RechargeLog> {
    /** 查询所有充值流水（带管理员登录名） */
    public List<RechargeLog> findAll() {
        String sql =
                "SELECT r.RechargeID   AS rechargeID, "
                        + "       r.CardNo       AS cardNo, "
                        + "       r.AdminID      AS adminID, "
                        + "       a.LoginName    AS adminName, "
                        + "       r.Amount       AS amount, "
                        + "       r.RechargeTime AS rechargeTime "
                        + "  FROM RechargeLog r "
                        + "  JOIN Admin a ON r.AdminID = a.AdminID "
                        + " ORDER BY r.RechargeTime DESC";
        return queryMultiply(sql, RechargeLog.class);
    }
}
