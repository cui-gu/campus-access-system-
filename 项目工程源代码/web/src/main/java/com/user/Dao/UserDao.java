package com.user.Dao;

import com.user.Dao.DaoException;
import com.user.model.OfficialUser;
import com.user.model.SocialUser;
import com.user.Util.SM4Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDao extends BaseDao {
    private static final Logger logger = LoggerFactory.getLogger(UserDao.class);

    // 添加社会用户
    public int addSocialUser(SocialUser user) throws DaoException {
        Connection conn = null;
        try {
            conn = getConnection();
            String sql = "INSERT INTO social_users (name, idCard, phone, visitorCount, auditStatus, appointmentDate) " +
                    "VALUES (?, ?, ?, ?, 'approved', ?)";

            try (PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                stmt.setString(1, user.getName());
                stmt.setString(2, SM4Util.encrypt(user.getIdCard()));
                stmt.setString(3, user.getPhone());
                stmt.setInt(4, user.getVisitorCount());
                stmt.setTimestamp(5, new Timestamp(user.getAppointmentDate().getTime())); // 明确类型

                int affectedRows = stmt.executeUpdate();
                if (affectedRows == 0) {
                    throw new SQLException("创建社会用户失败，无受影响行");
                }

                try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        return generatedKeys.getInt(1);
                    } else {
                        throw new SQLException("未获取到用户ID");
                    }
                }
            }
        } catch (SQLException e) {
            logger.error("添加社会用户失败: {}", e.getMessage(), e);
        } finally {
            closeConnection(conn); // 通用连接关闭
        }
        return 0;
    }

    // 查询社会用户
    public SocialUser getSocialUser(String idCard, String name) throws DaoException {
        Connection conn = null;
        try {
            conn = getConnection();
            String sql = "SELECT * FROM social_users WHERE idCard = ? AND name = ?";

            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setString(1, SM4Util.encrypt(idCard));
                stmt.setString(2, name);

                try (ResultSet rs = stmt.executeQuery()) {
                    if (rs.next()) {
                        SocialUser user = new SocialUser();
                        user.setId(rs.getInt("id"));
                        user.setName(rs.getString("name"));
                        user.setIdCard(SM4Util.decrypt(rs.getString("idCard")));
                        user.setPhone(rs.getString("phone"));
                        user.setVisitorCount(rs.getInt("visitorCount"));
                        user.setAuditStatus(rs.getString("auditStatus"));
                        user.setAppointmentDate(rs.getTimestamp("appointmentDate"));
                        return user;
                    }
                }
            }
        } catch (SQLException e) {
            logger.error("查询社会用户失败: {}", e.getMessage(), e);
        } finally {
            closeConnection(conn);
        }
        return null;
    }

    // 添加公务用户
    public int addOfficialUser(OfficialUser user) throws DaoException {
        Connection conn = null;
        try {
            conn = getConnection();
            String sql = "INSERT INTO official_users (name, idCard, phone, visitorCount, auditStatus, appointmentDate, officialHost, hostPhone) " +
                    "VALUES (?, ?, ?, ?, 'pending', ?, NULL, NULL)";

            try (PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                stmt.setString(1, user.getName());
                stmt.setString(2, SM4Util.encrypt(user.getIdCard()));
                stmt.setString(3, user.getPhone());
                stmt.setInt(4, user.getVisitorCount());
                stmt.setTimestamp(5, new Timestamp(user.getAppointmentDate().getTime())); // 明确类型

                int affectedRows = stmt.executeUpdate();
                if (affectedRows == 0) {
                    throw new SQLException("创建公务用户失败，无受影响行");
                }

                try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        return generatedKeys.getInt(1);
                    } else {
                        throw new SQLException("未获取到用户ID");
                    }
                }
            }
        } catch (SQLException e) {
            logger.error("添加公务用户失败: {}", e.getMessage(), e);
        } finally {
            closeConnection(conn);
        }
        return 0;
    }

    // 查询公务用户
    public OfficialUser getOfficialUser(String idCard, String name) throws DaoException {
        Connection conn = null;
        try {
            conn = getConnection();
            String sql = "SELECT * FROM official_users WHERE idCard = ? AND name = ?";

            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setString(1, SM4Util.encrypt(idCard));
                stmt.setString(2, name);

                try (ResultSet rs = stmt.executeQuery()) {
                    if (rs.next()) {
                        OfficialUser user = new OfficialUser();
                        user.setId(rs.getInt("id"));
                        user.setName(rs.getString("name"));
                        user.setIdCard(SM4Util.decrypt(rs.getString("idCard")));
                        user.setPhone(rs.getString("phone"));
                        user.setVisitorCount(rs.getInt("visitorCount"));
                        int status;
                        if(rs.getString("auditStatus").equals("pending"))
                            status=0;
                        else if(rs.getString("auditStatus").equals("approved"))
                            status=1;
                        else
                            status=2;
                        user.setAuditStatus(status);
                        user.setAppointmentDate(rs.getTimestamp("appointmentDate"));
                        user.setOfficialHost(rs.getString("officialHost"));
                        user.setHostPhone(rs.getString("hostPhone"));
                        return user;
                    }
                }
            }
        } catch (SQLException e) {
            logger.error("查询公务用户失败: {}", e.getMessage(), e);
        } finally {
            closeConnection(conn);
        }
        return null;
    }

    // 查询社会用户所有预约
    public List<SocialUser> getAllSocialUserAppointments(String idCard, String name) throws DaoException {
        List<SocialUser> appointments = new ArrayList<>();
        Connection conn = null;
        try {
            conn = getConnection();
            String sql = "SELECT * FROM social_appointments WHERE idCard = ? AND applicantName = ? ORDER BY appointmentDate DESC";

            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setString(1, SM4Util.encrypt(idCard));
                pstmt.setString(2, name);

                try (ResultSet rs = pstmt.executeQuery()) {
                    while (rs.next()) {
                        SocialUser user = new SocialUser();
                        user.setName(rs.getString("applicantName"));
                        user.setIdCard(SM4Util.decrypt(rs.getString("idCard")));
                        user.setPhone(rs.getString("phone"));
                        user.setVisitorCount(rs.getInt("visitorCount"));
                        user.setAuditStatus(rs.getString("auditStatus"));
                        user.setAppointmentDate(rs.getTimestamp("appointmentDate"));
                        appointments.add(user);
                    }
                }
            }
        } catch (SQLException e) {
            logger.error("查询社会用户预约失败: {}", e.getMessage(), e);
        } finally {
            closeConnection(conn);
        }
        return appointments;
    }

    // 查询公务用户所有预约
    public List<OfficialUser> getAllOfficialUserAppointments(String idCard, String name) throws DaoException {
        List<OfficialUser> appointments = new ArrayList<>();
        Connection conn = null;
        try {
            conn = getConnection();
            String sql = "SELECT * FROM official_appointments WHERE idCard = ? AND applicantName = ? ORDER BY appointmentDate DESC";

            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setString(1, SM4Util.encrypt(idCard));
                pstmt.setString(2, name);

                try (ResultSet rs = pstmt.executeQuery()) {
                    while (rs.next()) {
                        OfficialUser user = new OfficialUser();
                        user.setName(rs.getString("applicantName"));
                        user.setIdCard(SM4Util.decrypt(rs.getString("idCard")));
                        user.setPhone(rs.getString("phone"));
                        user.setVisitorCount(rs.getInt("visitorCount"));
                        user.setAuditStatus(rs.getInt("auditStatus"));
                        user.setAppointmentDate(rs.getTimestamp("appointmentDate"));
                        user.setOfficialHost(rs.getString("officialHost"));
                        user.setHostPhone(rs.getString("hostPhone"));
                        appointments.add(user);
                    }
                }
            }
        } catch (SQLException e) {
            logger.error("查询公务用户预约失败: {}", e.getMessage(), e);
        } finally {
            closeConnection(conn);
        }
        return appointments;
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