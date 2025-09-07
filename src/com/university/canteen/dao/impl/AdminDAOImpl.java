package com.university.canteen.dao.impl;

import com.university.canteen.dao.AdminDAO;
import com.university.canteen.util.JDBCUtilsByDruid;
import com.university.canteen.util.SecurityUtil;
import com.university.entity.Admin;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AdminDAOImpl implements AdminDAO {
    @Override
    public Admin login(String username, String password) throws Exception {
        String sql = "SELECT AdminID, LoginName, PasswordHash "
                + "FROM Admin WHERE LoginName = ?";
        try (Connection conn = JDBCUtilsByDruid.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String storedHash = rs.getString("PasswordHash");
                    // 用 SHA-256 对用户输入密码做哈希（不带盐）
                    String inputHash = SecurityUtil.sha256(password, "");
                    if (inputHash.equals(storedHash)) {
                        Admin a = new Admin();
                        a.setAdminID(rs.getInt("AdminID"));
                        a.setLoginName(rs.getString("LoginName"));
                        a.setPasswordHash(storedHash);
                        return a;
                    }
                }
            }
        }
        return null;
    }
}
