package com.university.canteen.dao;

import com.university.entity.Admin;

public interface AdminDAO {
    /**
     * 登录校验
     * @param username 用户名
     * @param password 明文密码 / 输入密码
     * @return Admin 对象 or null
     */
    Admin login(String username, String password) throws Exception;
}
