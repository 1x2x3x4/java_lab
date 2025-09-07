package com.university.canteen.dao;

import com.university.entity.LossReportLog;
import java.util.List;

public class LossReportLogDAO extends BasicDAO<LossReportLog> {
    /**
     * 查询所有挂失/补卡记录，并关联管理员账号
     */
    public List<LossReportLog> findAll() {
        String sql =
                "SELECT r.ReportID    AS reportID, "
                        + "       r.CardNo      AS cardNo, "
                        + "       r.AdminID     AS adminID, "
                        + "       a.LoginName   AS adminName, "
                        + "       r.ReportType  AS reportType, "
                        + "       r.NewCardNo   AS newCardNo, "
                        + "       r.ReportTime  AS reportTime "
                        + "  FROM LossReport r "
                        + "  JOIN Admin a ON r.AdminID = a.AdminID "
                        + " ORDER BY r.ReportTime DESC";
        return queryMultiply(sql, LossReportLog.class);
    }
}
