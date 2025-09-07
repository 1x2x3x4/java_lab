package com.university.entity;

public class Admin {
    private Integer AdminID;
    private String LoginName;
    private String PasswordHash;

    public Admin(Integer adminID, String loginName, String passwordHash) {
        AdminID = adminID;
        LoginName = loginName;
        PasswordHash = passwordHash;
    }

    public Admin() {
    }

    public Integer getAdminID() {
        return AdminID;
    }
    public void setAdminID(Integer adminID) {
        AdminID = adminID;
    }

    public String getLoginName() {
        return LoginName;
    }

    public void setLoginName(String loginName) {
        LoginName = loginName;
    }

    public String getPasswordHash() {
        return PasswordHash;
    }

    public void setPasswordHash(String passwordHash) {
        PasswordHash = passwordHash;
    }

    @Override
    public String toString() {
        return "Admin{" +
                "AdminID=" + AdminID +
                ", LoginName='" + LoginName + '\'' +
                ", PasswordHash='" + PasswordHash + '\'' +
                '}';
    }
}
