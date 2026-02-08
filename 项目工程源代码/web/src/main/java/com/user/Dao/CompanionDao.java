package com.user.Dao;

import com.user.Dao.DaoException;
import com.user.model.OfficialCompanion;
import com.user.model.SocialCompanion;
import com.user.Util.SM4Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.*;
import java.util.List;

public class CompanionDao extends BaseDao {
    private static final Logger logger = LoggerFactory.getLogger(CompanionDao.class);

    // 添加社会预约陪同人员
    public void addSocialCompanions(String appointmentId, List<SocialCompanion> companions) throws DaoException {
        Connection conn = null;
        try {
            conn = getConnection(); // 获取新连接
            String sql = "INSERT INTO social_companions (appointment_id, name, id_card, phone) VALUES (?, ?, ?, ?)";

            try (PreparedStatement stmt = conn.prepareStatement(sql)) { // try-with-resources自动关闭stmt
                for (SocialCompanion companion : companions) {
                    stmt.setString(1, appointmentId);
                    stmt.setString(2, companion.getName());
                    stmt.setString(3, SM4Util.encrypt(companion.getIdCard()));
                    stmt.setString(4, companion.getPhone());
                    stmt.addBatch();
                }
                stmt.executeBatch(); // 执行批量插入
            }
        } catch (SQLException e) {
            logger.error("添加社会陪同人员失败: {}", e.getMessage(), e);
        } finally {
            closeConnection(conn); // 通用连接关闭方法
        }
    }

    // 添加公务预约陪同人员
    public void addOfficialCompanions(String appointmentId, List<OfficialCompanion> companions) throws DaoException {
        Connection conn = null;
        try {
            conn = getConnection();
            String sql = "INSERT INTO official_companions (appointment_id, name, id_card, phone) VALUES (?, ?, ?, ?)";

            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                for (OfficialCompanion companion : companions) {
                    stmt.setString(1, appointmentId);
                    stmt.setString(2, companion.getName());
                    stmt.setString(3, SM4Util.encrypt(companion.getIdCard()));
                    stmt.setString(4, companion.getPhone());
                    stmt.addBatch();
                }
                stmt.executeBatch();
            }
        } catch (SQLException e) {
            logger.error("添加公务陪同人员失败: {}", e.getMessage(), e);
        } finally {
            closeConnection(conn);
        }
    }

    // 通用连接关闭方法
    private void closeConnection(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                logger.error("关闭数据库连接失败: {}", e.getMessage(), e);
            }
        }
    }
}