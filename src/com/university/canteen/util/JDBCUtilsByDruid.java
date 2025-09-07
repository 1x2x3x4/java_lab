package com.university.canteen.util;

import com.alibaba.druid.pool.DruidDataSourceFactory;

import javax.sql.DataSource;
import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

/**
 * 使用德鲁伊连接的工具类
 */
public class JDBCUtilsByDruid {
    //提供一个数据池属性
    private static DataSource dataSource;

    //给数据池属性进行初始化
    static{
        Properties properties = new Properties();
        try {
            //因为是web项目，工作目录在out，文件的加载使用类加载器
            //JDBCUtilsByDruid.class.getClassLoader() 拿到类加载器
            properties.load(JDBCUtilsByDruid.class.getClassLoader().getResourceAsStream("db.properties"));
            //properties.load(new FileInputStream("src\\Druid.properties"));
             dataSource
                    = DruidDataSourceFactory.createDataSource(properties);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    //提供连接方法
    public static Connection getConnection() throws Exception {
        return dataSource.getConnection();
    }

    //将连接放回连接池
    //结果集
    //执行sql语句
    //连接

    public static void closeCon(ResultSet resultSet, Statement statement, Connection connection) {
        try {
            if (resultSet != null) {
                resultSet.close();
            }
            if (statement != null) {
                statement.close();
            }
            if (connection != null) {
                connection.close();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
