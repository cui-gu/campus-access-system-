package com.user.Dao;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class BaseDao {
    private static final Logger logger = Logger.getLogger(BaseDao.class.getName());

    DataSource dataSource = null;

    public BaseDao() {
        try {
            Context context = new InitialContext();
            dataSource = (DataSource) context.lookup("java:comp/env/jdbc/webstoreDS");
        } catch (NamingException ne) {
            logger.log(Level.SEVERE, "JNDI 查找数据源失败", ne);
        }
    }

    public Connection getConnection() throws DaoException {
        Connection conn = null;
        try {
            conn = dataSource.getConnection();
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "获取数据库连接失败", e);
            throw new RuntimeException(e);
        }
        return conn;
    }
}