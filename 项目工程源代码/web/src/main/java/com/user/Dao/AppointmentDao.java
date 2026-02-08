package com.user.Dao;

import com.user.Dao.DaoException;
import com.user.model.*;
import com.user.Util.SM4Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.*;
import java.util.List;

public class AppointmentDao extends BaseDao {
    private static final Logger logger = LoggerFactory.getLogger(AppointmentDao.class);

    // 添加社会预约（加密申请人身份证号）
    public void addSocialAppointment(SocialAppointment appointment, List<SocialCompanion> companions) throws DaoException {
        Connection conn = null;
        try {
            // 获取数据库连接
            conn = getConnection();
            conn.setAutoCommit(false);

            // 主预约插入
            String sql = "INSERT INTO social_appointments (" +
                    "appointmentId, applicantName, idCard, unit, phone, campus, " +
                    "appointmentDate, entryTime, exitTime, applyDate, auditStatus, " +
                    "visitorCount, vehicleInfo, transport) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, 1, ?, ?, ?)";

            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                setSocialAppointmentParameters(stmt, appointment);
                stmt.executeUpdate();
            }

            // 陪同人员插入
            if (companions != null && !companions.isEmpty()) {
                insertSocialCompanions(conn, appointment, companions);
            }

            conn.commit();
        } catch (SQLException e) {
            // 事务回滚
            rollbackTransaction(conn);
            logger.error("创建社会预约失败: {}", e.getMessage(), e);
        } finally {
            // 关闭连接并恢复自动提交状态
            closeConnection(conn);
        }
    }

    // 添加公务预约（加密申请人身份证号）
    public void addOfficialAppointment(OfficialAppointment appointment, List<OfficialCompanion> companions) throws DaoException {
        Connection conn = null;
        try {
            conn = getConnection();
            conn.setAutoCommit(false);

            // 主预约插入
            String sql = "INSERT INTO official_appointments (" +
                    "appointmentId, applicantName, idCard, unit, phone, campus, " +
                    "appointmentDate, entryTime, exitTime, applyDate, auditStatus, " +
                    "visitorCount, vehicleInfo, officialDepartment, officialHost, officialReason, transport, hostPhone) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, 0, ?, ?, ?, NULL, ?, ?, NULL)";

            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                setOfficialAppointmentParameters(stmt, appointment);
                stmt.executeUpdate();
            }

            // 陪同人员插入
            if (companions != null && !companions.isEmpty()) {
                insertOfficialCompanions(conn, appointment, companions);
            }

            conn.commit();
        } catch (SQLException e) {
            rollbackTransaction(conn);
            logger.error("创建公务预约失败: {}", e.getMessage(), e);
        } finally {
            closeConnection(conn);
        }
    }

    private void setSocialAppointmentParameters(PreparedStatement stmt, SocialAppointment appointment) throws SQLException {
        stmt.setString(1, appointment.getAppointmentId());
        stmt.setString(2, appointment.getApplicantName());
        stmt.setString(3, SM4Util.encrypt(appointment.getIdCard()));
        stmt.setString(4, appointment.getUnit());
        stmt.setString(5, appointment.getPhone());
        stmt.setString(6, appointment.getCampus());
        stmt.setTimestamp(7, new Timestamp(appointment.getAppointmentDate().getTime()));
        stmt.setString(8, appointment.getEntryTime());
        stmt.setString(9, appointment.getExitTime());
        stmt.setTimestamp(10, new Timestamp(appointment.getApplyDate().getTime()));
        stmt.setInt(11, appointment.getVisitorCount());
        stmt.setString(12, appointment.getVehicleInfo());
        stmt.setString(13, appointment.getTransport());
    }

    private void insertSocialCompanions(Connection conn, SocialAppointment appointment, List<SocialCompanion> companions) throws SQLException {
        String sqlCompanion = "INSERT INTO social_companions (" +
                "appointment_id, name, id_card, phone) " +
                "VALUES (?, ?, ?, ?)";

        try (PreparedStatement stmt = conn.prepareStatement(sqlCompanion)) {
            for (SocialCompanion companion : companions) {
                stmt.setString(1, appointment.getAppointmentId());
                stmt.setString(2, companion.getName());
                stmt.setString(3, SM4Util.encrypt(companion.getIdCard()));
                stmt.setString(4, companion.getPhone());
                stmt.addBatch();
            }
            stmt.executeBatch();
        }
    }

    private void setOfficialAppointmentParameters(PreparedStatement stmt, OfficialAppointment appointment) throws SQLException {
        stmt.setString(1, appointment.getAppointmentId());
        stmt.setString(2, appointment.getApplicantName());
        stmt.setString(3, SM4Util.encrypt(appointment.getIdCard()));
        stmt.setString(4, appointment.getUnit());
        stmt.setString(5, appointment.getPhone());
        stmt.setString(6, appointment.getCampus());
        stmt.setTimestamp(7, new Timestamp(appointment.getAppointmentDate().getTime()));
        stmt.setString(8, appointment.getEntryTime());
        stmt.setString(9, appointment.getExitTime());
        stmt.setTimestamp(10, new Timestamp(appointment.getApplyDate().getTime()));
        stmt.setInt(11, appointment.getVisitorCount());
        stmt.setString(12, appointment.getVehicleInfo());
        stmt.setString(13, appointment.getOfficialDepartment());
        stmt.setString(14, appointment.getOfficialReason());
        stmt.setString(15, appointment.getTransport());
    }

    private void insertOfficialCompanions(Connection conn, OfficialAppointment appointment, List<OfficialCompanion> companions) throws SQLException {
        String sqlCompanion = "INSERT INTO official_companions (" +
                "appointment_id, name, id_card, phone) " +
                "VALUES (?, ?, ?, ?)";

        try (PreparedStatement stmt = conn.prepareStatement(sqlCompanion)) {
            for (OfficialCompanion companion : companions) {
                stmt.setString(1, appointment.getAppointmentId());
                stmt.setString(2, companion.getName());
                stmt.setString(3, SM4Util.encrypt(companion.getIdCard()));
                stmt.setString(4, companion.getPhone());
                stmt.addBatch();
            }
            stmt.executeBatch();
        }
    }

    // 通用事务回滚方法
    private void rollbackTransaction(Connection conn) {
        if (conn != null) {
            try {
                conn.rollback();
            } catch (SQLException e) {
                logger.error("事务回滚失败: {}", e.getMessage(), e);
            }
        }
    }

    // 通用连接关闭方法
    private void closeConnection(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                logger.error("数据库连接关闭失败: {}", e.getMessage(), e);
            }
        }
    }

    // 以下为原有结果集映射方法（保持不变）
    private SocialAppointment mapToSocialAppointment(ResultSet rs) throws DaoException, SQLException {
        SocialAppointment appt = new SocialAppointment();
        appt.setAppointmentId(rs.getString("appointmentId"));
        appt.setApplicantName(rs.getString("applicantName"));

        String encryptedIdCard = rs.getString("idCard");
        appt.setIdCard(SM4Util.decrypt(encryptedIdCard));

        appt.setUnit(rs.getString("unit"));
        appt.setPhone(rs.getString("phone"));
        appt.setCampus(rs.getString("campus"));
        appt.setAppointmentDate(rs.getTimestamp("appointmentDate"));
        appt.setEntryTime(rs.getString("entryTime"));
        appt.setExitTime(rs.getString("exitTime"));
        appt.setApplyDate(rs.getTimestamp("applyDate"));
        appt.setAuditStatus(rs.getInt("auditStatus"));
        appt.setVisitorCount(rs.getInt("visitorCount"));
        appt.setVehicleInfo(rs.getString("vehicleInfo"));
        appt.setTransport(rs.getString("transport"));
        return appt;
    }

    private OfficialAppointment mapToOfficialAppointment(ResultSet rs) throws DaoException, SQLException {
        OfficialAppointment appt = new OfficialAppointment();
        appt.setAppointmentId(rs.getString("appointmentId"));
        appt.setApplicantName(rs.getString("applicantName"));

        String encryptedIdCard = rs.getString("idCard");
        appt.setIdCard(SM4Util.decrypt(encryptedIdCard));

        appt.setUnit(rs.getString("unit"));
        appt.setPhone(rs.getString("phone"));
        appt.setCampus(rs.getString("campus"));
        appt.setAppointmentDate(rs.getTimestamp("appointmentDate"));
        appt.setEntryTime(rs.getString("entryTime"));
        appt.setExitTime(rs.getString("exitTime"));
        appt.setApplyDate(rs.getTimestamp("applyDate"));
        appt.setAuditStatus(rs.getInt("auditStatus"));
        appt.setVisitorCount(rs.getInt("visitorCount"));
        appt.setVehicleInfo(rs.getString("vehicleInfo"));
        appt.setOfficialDepartment(rs.getString("officialDepartment"));
        appt.setOfficialHost(rs.getString("officialHost"));
        appt.setOfficialReason(rs.getString("officialReason"));
        appt.setTransport(rs.getString("transport"));
        appt.setHostPhone(rs.getString("hostPhone"));
        return appt;
    }
}