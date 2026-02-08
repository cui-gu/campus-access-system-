package com.platform.Dao;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class BaseDao {
    // 声明 Logger 实例（建议使用当前类名作为日志名称）
    private static final Logger logger = Logger.getLogger(BaseDao.class.getName());

    DataSource dataSource = null;

    public BaseDao() {
        try {
            Context context = new InitialContext();
            dataSource = (DataSource) context.lookup("java:comp/env/jdbc/webstoreDS");
        } catch (NamingException ne) {
            // 使用 logger 记录异常（替代 System.out.println）
            logger.log(Level.SEVERE, "JNDI 查找数据源失败", ne);
        }
    }

    public Connection getConnection() throws DaoException {
        Connection conn = null;
        try {
            conn = dataSource.getConnection();
        } catch (SQLException e) {
            // 使用 logger 记录 SQL 异常
            logger.log(Level.SEVERE, "获取数据库连接失败", e);
            throw new RuntimeException(e);
        }
        return conn;
    }

    // 添加关闭连接的工具方法
    public void close(Connection conn, Statement stmt, ResultSet rs) {
        try {
            if (rs != null) rs.close();
            if (stmt != null) stmt.close();
            if (conn != null) conn.close(); // 归还连接到池
        } catch (SQLException e) {
            // 使用 logger 记录资源关闭失败
            logger.log(Level.WARNING, "关闭数据库资源失败", e);
        }
    }
}