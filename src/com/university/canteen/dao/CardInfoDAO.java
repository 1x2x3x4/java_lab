package com.university.canteen.dao;

import com.university.entity.CardInfo;

import java.util.ArrayList;
import java.util.List;

public class CardInfoDAO extends BasicDAO<CardInfo> {
    /**
     * 查询所有餐卡及对应学生信息
     */
    public List<CardInfo> findAll() {
        String sql = ""
                + "SELECT c.CardNo AS cardNo, "
                + "       s.StudentID AS studentID, "
                + "       s.Name    AS studentName, "
                + "       s.ClassName   AS className, "
                + "       c.Balance AS balance, "
                + "       c.Status  AS status "
                + "  FROM card c "
                + "  JOIN Student s ON c.StudentID = s.StudentID";
        return queryMultiply(sql, CardInfo.class);
    }

    /** 根据卡号查询单条 CardInfo */
    public CardInfo findByCardNo(String cardNo) {
        String sql =
                "SELECT c.CardNo    AS cardNo, "
                        + "       s.StudentID AS studentID, "
                        + "       s.Name      AS studentName, "
                        + "       s.ClassName AS className, "
                        + "       c.Balance   AS balance, "
                        + "       c.Status    AS status "
                        + "  FROM Card c "
                        + "  JOIN Student s ON c.StudentID = s.StudentID "
                        + " WHERE c.CardNo = ?";
        return querySingle(sql, CardInfo.class, cardNo);
    }

    /**
     * 按学号、卡号、姓名三要素动态查询
     */
    public List<CardInfo> findByCriteria(String studentID, String cardNo, String studentName) {
        StringBuilder sql = new StringBuilder(
                "SELECT c.CardNo    AS cardNo, " +
                        "       s.StudentID AS studentID, " +
                        "       s.Name      AS studentName, " +
                        "       s.ClassName AS className, " +
                        "       c.Balance   AS balance, " +
                        "       c.Status    AS status " +
                        "  FROM card c " +
                        "  JOIN Student s ON c.StudentID = s.StudentID " +
                        " WHERE 1=1"
        );
        List<Object> params = new ArrayList<>();

        if (studentID != null && !studentID.trim().isEmpty()) {
            sql.append(" AND s.StudentID = ?");
            params.add(Integer.parseInt(studentID.trim()));
        }
        if (cardNo != null && !cardNo.trim().isEmpty()) {
            sql.append(" AND c.CardNo LIKE ?");
            params.add("%" + cardNo.trim() + "%");
        }
        if (studentName != null && !studentName.trim().isEmpty()) {
            sql.append(" AND s.Name LIKE ?");
            params.add("%" + studentName.trim() + "%");
        }

        return queryMultiply(sql.toString(), CardInfo.class, params.toArray());
    }
}
