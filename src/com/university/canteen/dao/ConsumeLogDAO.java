package com.university.canteen.dao;

import com.university.entity.ConsumeLog;

import java.util.List;

public class ConsumeLogDAO extends BasicDAO<ConsumeLog> {
    /** 查询所有消费流水，按时间倒序 */
    public List<ConsumeLog> findAll() {
        String sql =
                "SELECT r.ConsumeID AS consumeID, "
                        + "       r.CardNo    AS cardNo, "
                        + "       r.Amount    AS amount, "
                        + "       r.Item      AS item, "
                        + "       r.PayTime   AS payTime "
                        + "  FROM ConsumeLog r "
                        + " ORDER BY r.PayTime DESC";
        return queryMultiply(sql, ConsumeLog.class);
    }
}
