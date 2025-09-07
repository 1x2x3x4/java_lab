package com.university.canteen.dao;

public class LossReportDAO extends BasicDAO<Object> {
    /**
     * 插入挂失/补卡记录
     * @param cardNo     原卡号
     * @param adminID    管理员 ID
     * @param reportType '挂失' 或 '补卡'
     * @param newCardNo  补卡时填写的新卡号，挂失时传 null
     */

    public int insertReport(String cardNo, int adminID, String reportType, String newCardNo) {
        String sql = "INSERT INTO LossReport(CardNo, AdminID, ReportType, NewCardNo) VALUES(?,?,?,?)";
        return update(sql, cardNo, adminID, reportType, newCardNo);
    }


}
