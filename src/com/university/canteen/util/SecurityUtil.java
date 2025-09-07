package com.university.canteen.util;

import javax.xml.bind.DatatypeConverter;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;

public class SecurityUtil {

    /** 生成 16 字节（32 hex 字符）盐 */
    public static String generateSalt() {
        byte[] salt = new byte[16];
        new SecureRandom().nextBytes(salt);
        return DatatypeConverter.printHexBinary(salt);
    }

    /** 计算 SHA-256(salt(无) + password) */
    public static String sha256(String password, String salt) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            md.update(DatatypeConverter.parseHexBinary(salt));
            byte[] hashed = md.digest(password.getBytes(StandardCharsets.UTF_8));
            return DatatypeConverter.printHexBinary(hashed).toLowerCase();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /** 验证密码 */
    public static boolean verify(String password, String salt, String expectedHash) {
        return sha256(password, salt).equals(expectedHash);
    }
}
