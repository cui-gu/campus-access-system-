package com.platform.Dao;

import com.platform.model.SocialAppointment;
import com.user.Util.SM4Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.*;
import java.util.ArrayList;
import java.util.Date;

public class SocialAppointmentDao extends BaseDao {
    private BaseDao baseDao = new BaseDao();

    private static final Logger logger = (Logger) LoggerFactory.getLogger(SocialAppointmentDao.class);

    // 分页查询预约列表
    public ArrayList<SocialAppointment> searchAppointments(
            Date applyDate, Date appointmentDate, String campus,
            String unit, String applicantName, String idCard,
            Integer auditStatus, int pageNum, int pageSize) throws DaoException {

        ArrayList<SocialAppointment> appointmentList = new ArrayList<>();
        StringBuilder sqlBuilder = new StringBuilder("SELECT * FROM social_appointments WHERE 1=1");
        ArrayList<Object> params = new ArrayList<>();

        if (applyDate != null) {
            sqlBuilder.append(" AND applyDate = ?");
            params.add(new java.sql.Date(applyDate.getTime()));
        }

        if (appointmentDate != null) {
            sqlBuilder.append(" AND appointmentDate = ?");
            params.add(new java.sql.Date(appointmentDate.getTime()));
        }

        if (campus != null && !campus.isEmpty()) {
            sqlBuilder.append(" AND campus = ?");
            params.add(campus);
        }

        if (unit != null && !unit.isEmpty()) {
            sqlBuilder.append(" AND unit LIKE ?");
            params.add("%" + unit + "%");
        }

        if (applicantName != null && !applicantName.isEmpty()) {
            sqlBuilder.append(" AND applicantName LIKE ?");
            params.add("%" + applicantName + "%");
        }

        if (idCard != null && !idCard.isEmpty()) {
            try {
                // 使用 SM4Util 类的静态方法进行加密
                String encryptedIdCard = SM4Util.encrypt(idCard);
                sqlBuilder.append(" AND idCard LIKE ?");
                params.add("%" + encryptedIdCard + "%");
                logger.debug("身份证号加密成功，用于查询");
            } catch (Exception e) {
                logger.error("身份证号加密失败，查询条件将被忽略: {}", idCard, e);
                // 加密失败时，不添加该查询条件，避免影响整个查询
            }
        }

        if (auditStatus != null) {
            sqlBuilder.append(" AND auditStatus = ?");
            params.add(auditStatus);
        }

        sqlBuilder.append(" ORDER BY applyDate DESC");
        sqlBuilder.append(" LIMIT ? OFFSET ?");
        params.add(pageSize);
        params.add((pageNum - 1) * pageSize);

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sqlBuilder.toString())) {

            for (int i = 0; i < params.size(); i++) {
                pstmt.setObject(i + 1, params.get(i));
            }

            try (ResultSet rst = pstmt.executeQuery()) {
                while (rst.next()) {
                    SocialAppointment appointment = mapResultSetToAppointment(rst);
                    appointmentList.add(appointment);
                }
            }
        } catch (SQLException se) {
            logger.error("分页查询预约失败: {}", se.getMessage(), se);
            throw new DaoException("分页查询预约失败: " + se.getMessage());
        }
        return appointmentList;
    }

    // 查询总记录数（用于分页）
    public int getTotalCount(
            Date applyDate, Date appointmentDate, String campus,
            String unit, String applicantName, String idCard,
            Integer auditStatus) throws DaoException {

        StringBuilder sqlBuilder = new StringBuilder("SELECT COUNT(*) FROM social_appointments WHERE 1=1");
        ArrayList<Object> params = new ArrayList<>();

        if (applyDate != null) {
            sqlBuilder.append(" AND applyDate = ?");
            params.add(new java.sql.Date(applyDate.getTime()));
        }

        if (appointmentDate != null) {
            sqlBuilder.append(" AND appointmentDate = ?");
            params.add(new java.sql.Date(appointmentDate.getTime()));
        }

        if (campus != null && !campus.isEmpty()) {
            sqlBuilder.append(" AND campus = ?");
            params.add(campus);
        }

        if (unit != null && !unit.isEmpty()) {
            sqlBuilder.append(" AND unit LIKE ?");
            params.add("%" + unit + "%");
        }

        if (applicantName != null && !applicantName.isEmpty()) {
            sqlBuilder.append(" AND applicantName LIKE ?");
            params.add("%" + applicantName + "%");
        }

        if (idCard != null && !idCard.isEmpty()) {
            try {
                // 使用 SM4Util 类的静态方法进行加密
                String encryptedIdCard = SM4Util.encrypt(idCard);
                sqlBuilder.append(" AND idCard LIKE ?");
                params.add("%" + encryptedIdCard + "%");
                logger.debug("身份证号加密成功，用于统计总数");
            } catch (Exception e) {
                logger.error("身份证号加密失败，查询条件将被忽略: {}", idCard, e);
                // 加密失败时，不添加该查询条件，避免影响整个查询
            }
        }

        if (auditStatus != null) {
            sqlBuilder.append(" AND auditStatus = ?");
            params.add(auditStatus);
        }

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sqlBuilder.toString())) {

            for (int i = 0; i < params.size(); i++) {
                pstmt.setObject(i + 1, params.get(i));
            }

            try (ResultSet rst = pstmt.executeQuery()) {
                if (rst.next()) {
                    return rst.getInt(1);
                }
            }
        } catch (SQLException se) {
            logger.error("查询总记录数失败: {}", se.getMessage(), se);
            throw new DaoException("查询总记录数失败: " + se.getMessage());
        }
        return 0;
    }


    // 根据ID查询预约详情
    public SocialAppointment getAppointmentById(String appointmentId) throws DaoException {
        String sql = "SELECT * FROM social_appointments WHERE appointmentId = ?";
        SocialAppointment appointment = null;

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, appointmentId);
            try (ResultSet rst = pstmt.executeQuery()) {
                if (rst.next()) {
                    appointment = mapResultSetToAppointment(rst);
                }
            }
        } catch (SQLException se) {
            se.printStackTrace();
            throw new DaoException("查询预约详情失败: " + se.getMessage());
        }
        return appointment;
    }

    // 按申请日期统计预约次数
    public int countAppointmentsByApplyPeriod(String startDate, String endDate, String campus) throws DaoException {
        StringBuilder sqlBuilder = new StringBuilder("SELECT COUNT(*) FROM social_appointments WHERE 1=1");
        ArrayList<Object> params = new ArrayList<>();

        if (startDate != null && !startDate.isEmpty()) {
            sqlBuilder.append(" AND applyDate >= ?");
            params.add(startDate);
        }

        if (endDate != null && !endDate.isEmpty()) {
            sqlBuilder.append(" AND applyDate <= ?");
            params.add(endDate);
        }

        if (campus != null && !campus.isEmpty()) {
            sqlBuilder.append(" AND campus = ?");
            params.add(campus);
        }

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sqlBuilder.toString())) {

            for (int i = 0; i < params.size(); i++) {
                pstmt.setObject(i + 1, params.get(i));
            }

            try (ResultSet rst = pstmt.executeQuery()) {
                if (rst.next()) {
                    return rst.getInt(1);
                }
            }
        } catch (SQLException se) {
            se.printStackTrace();
            throw new DaoException("按申请日期统计预约次数失败: " + se.getMessage());
        }
        return 0;
    }

    // 按申请日期统计预约人次
    public int countPersonsByApplyPeriod(String startDate, String endDate, String campus) throws DaoException {
        StringBuilder sqlBuilder = new StringBuilder("SELECT SUM(visitorCount) FROM social_appointments WHERE 1=1");
        ArrayList<Object> params = new ArrayList<>();

        if (startDate != null && !startDate.isEmpty()) {
            sqlBuilder.append(" AND applyDate >= ?");
            params.add(startDate);
        }

        if (endDate != null && !endDate.isEmpty()) {
            sqlBuilder.append(" AND applyDate <= ?");
            params.add(endDate);
        }

        if (campus != null && !campus.isEmpty()) {
            sqlBuilder.append(" AND campus = ?");
            params.add(campus);
        }

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sqlBuilder.toString())) {

            for (int i = 0; i < params.size(); i++) {
                pstmt.setObject(i + 1, params.get(i));
            }

            try (ResultSet rst = pstmt.executeQuery()) {
                if (rst.next()) {
                    // 确保处理可能的NULL值
                    int sum = rst.getInt(1);
                    return rst.wasNull() ? 0 : sum;
                }
            }
        } catch (SQLException se) {
            se.printStackTrace();
            throw new DaoException("按申请日期统计预约人次失败: " + se.getMessage());
        }
        return 0;
    }

    // 按申请日期和校区统计预约次数
    public ArrayList<CampusAppointmentCount> countAppointmentsByCampusApplyPeriod(String startDate, String endDate) throws DaoException {
        ArrayList<CampusAppointmentCount> result = new ArrayList<>();
        StringBuilder sqlBuilder = new StringBuilder("SELECT campus, COUNT(*) as count FROM social_appointments WHERE 1=1");
        ArrayList<Object> params = new ArrayList<>();

        if (startDate != null && !startDate.isEmpty()) {
            sqlBuilder.append(" AND applyDate >= ?");
            params.add(startDate);
        }

        if (endDate != null && !endDate.isEmpty()) {
            sqlBuilder.append(" AND applyDate <= ?");
            params.add(endDate);
        }

        sqlBuilder.append(" GROUP BY campus");

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sqlBuilder.toString())) {

            for (int i = 0; i < params.size(); i++) {
                pstmt.setObject(i + 1, params.get(i));
            }

            try (ResultSet rst = pstmt.executeQuery()) {
                while (rst.next()) {
                    String campus = rst.getString("campus");
                    int count = rst.getInt("count");
                    result.add(new CampusAppointmentCount(campus, count));
                }
            }
        } catch (SQLException se) {
            se.printStackTrace();
            throw new DaoException("按申请日期和校区统计预约失败: " + se.getMessage());
        }
        return result;
    }

    // 统计指定时间段内的预约次数
    public int countAppointmentsByPeriod(String startDate, String endDate, String campus) throws DaoException {
        StringBuilder sqlBuilder = new StringBuilder("SELECT COUNT(*) FROM social_appointments WHERE 1=1");
        ArrayList<Object> params = new ArrayList<>();

        if (startDate != null && !startDate.isEmpty()) {
            sqlBuilder.append(" AND appointmentDate >= ?");
            params.add(startDate);
        }

        if (endDate != null && !endDate.isEmpty()) {
            sqlBuilder.append(" AND appointmentDate <= ?");
            params.add(endDate);
        }

        if (campus != null && !campus.isEmpty()) {
            sqlBuilder.append(" AND campus = ?");
            params.add(campus);
        }

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sqlBuilder.toString())) {

            for (int i = 0; i < params.size(); i++) {
                pstmt.setObject(i + 1, params.get(i));
            }

            try (ResultSet rst = pstmt.executeQuery()) {
                if (rst.next()) {
                    return rst.getInt(1);
                }
            }
        } catch (SQLException se) {
            se.printStackTrace();
            throw new DaoException("统计预约次数失败: " + se.getMessage());
        }
        return 0;
    }

    // 统计指定时间段内的预约人次
    public int countPersonsByPeriod(String startDate, String endDate, String campus) throws DaoException {
        StringBuilder sqlBuilder = new StringBuilder("SELECT SUM(visitorCount) FROM social_appointments WHERE 1=1");
        ArrayList<Object> params = new ArrayList<>();

        if (startDate != null && !startDate.isEmpty()) {
            sqlBuilder.append(" AND appointmentDate >= ?");
            params.add(startDate);
        }

        if (endDate != null && !endDate.isEmpty()) {
            sqlBuilder.append(" AND appointmentDate <= ?");
            params.add(endDate);
        }

        if (campus != null && !campus.isEmpty()) {
            sqlBuilder.append(" AND campus = ?");
            params.add(campus);
        }

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sqlBuilder.toString())) {

            for (int i = 0; i < params.size(); i++) {
                pstmt.setObject(i + 1, params.get(i));
            }

            try (ResultSet rst = pstmt.executeQuery()) {
                if (rst.next()) {
                    // 确保处理可能的NULL值
                    int sum = rst.getInt(1);
                    return rst.wasNull() ? 0 : sum;
                }
            }
        } catch (SQLException se) {
            se.printStackTrace();
            throw new DaoException("统计预约人次失败: " + se.getMessage());
        }
        return 0;
    }

    // 按校区统计预约次数
    public ArrayList<CampusAppointmentCount> countAppointmentsByCampus(String startDate, String endDate) throws DaoException {
        ArrayList<CampusAppointmentCount> result = new ArrayList<>();
        StringBuilder sqlBuilder = new StringBuilder("SELECT campus, COUNT(*) as count FROM social_appointments WHERE 1=1");
        ArrayList<Object> params = new ArrayList<>();

        if (startDate != null && !startDate.isEmpty()) {
            sqlBuilder.append(" AND appointmentDate >= ?");
            params.add(startDate);
        }

        if (endDate != null && !endDate.isEmpty()) {
            sqlBuilder.append(" AND appointmentDate <= ?");
            params.add(endDate);
        }

        sqlBuilder.append(" GROUP BY campus");

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sqlBuilder.toString())) {

            for (int i = 0; i < params.size(); i++) {
                pstmt.setObject(i + 1, params.get(i));
            }

            try (ResultSet rst = pstmt.executeQuery()) {
                while (rst.next()) {
                    String campus = rst.getString("campus");
                    int count = rst.getInt("count");
                    result.add(new CampusAppointmentCount(campus, count));
                }
            }
        } catch (SQLException se) {
            se.printStackTrace();
            throw new DaoException("按校区统计预约失败: " + se.getMessage());
        }
        return result;
    }

    // 按审核状态统计预约次数
    public ArrayList<AuditStatusCount> countAppointmentsByAuditStatus(String startDate, String endDate, String campus) throws DaoException {
        ArrayList<AuditStatusCount> result = new ArrayList<>();
        StringBuilder sqlBuilder = new StringBuilder("SELECT auditStatus, COUNT(*) as count FROM social_appointments WHERE 1=1");
        ArrayList<Object> params = new ArrayList<>();

        if (startDate != null && !startDate.isEmpty()) {
            sqlBuilder.append(" AND appointmentDate >= ?");
            params.add(startDate);
        }

        if (endDate != null && !endDate.isEmpty()) {
            sqlBuilder.append(" AND appointmentDate <= ?");
            params.add(endDate);
        }

        if (campus != null && !campus.isEmpty()) {
            sqlBuilder.append(" AND campus = ?");
            params.add(campus);
        }

        sqlBuilder.append(" GROUP BY auditStatus");

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sqlBuilder.toString())) {

            for (int i = 0; i < params.size(); i++) {
                pstmt.setObject(i + 1, params.get(i));
            }

            try (ResultSet rst = pstmt.executeQuery()) {
                while (rst.next()) {
                    int status = rst.getInt("auditStatus");
                    int count = rst.getInt("count");
                    result.add(new AuditStatusCount(status, count));
                }
            }
        } catch (SQLException se) {
            se.printStackTrace();
            throw new DaoException("按审核状态统计预约失败: " + se.getMessage());
        }
        return result;
    }

    // 内部类：校区统计结果
    public static class CampusAppointmentCount {
        private String campus;
        private int count;

        public CampusAppointmentCount(String campus, int count) {
            this.campus = campus;
            this.count = count;
        }

        public String getCampus() {
            return campus;
        }

        public int getCount() {
            return count;
        }
    }

    // 内部类：审核状态统计结果
    public static class AuditStatusCount {
        private int status;
        private int count;

        public AuditStatusCount(int status, int count) {
            this.status = status;
            this.count = count;
        }

        public int getStatus() {
            return status;
        }

        public int getCount() {
            return count;
        }
    }

    private SocialAppointment mapResultSetToAppointment(ResultSet rst) throws SQLException {
        SocialAppointment appointment = new SocialAppointment();

        appointment.setAppointmentId(rst.getString("appointmentId"));
        appointment.setApplicantName(rst.getString("applicantName"));

        // 对数据库中加密的身份证号进行解密
        String encryptedIdCard = rst.getString("idCard");
        if (encryptedIdCard != null && !encryptedIdCard.isEmpty()) {
            try {
                // 使用 SM4Util 类的静态方法进行解密
                String decryptedIdCard = SM4Util.decrypt(encryptedIdCard);
                appointment.setIdCard(decryptedIdCard);
                logger.debug("身份证号解密成功");
            } catch (Exception e) {
                logger.error("身份证号解密失败，密文: {}", encryptedIdCard, e);
                appointment.setIdCard("***解密失败***");
                // 不抛出异常，允许其他字段继续映射
            }
        }

        appointment.setUnit(rst.getString("unit"));
        appointment.setPhone(rst.getString("phone"));
        appointment.setCampus(rst.getString("campus"));
        appointment.setAppointmentDate(rst.getTimestamp("appointmentDate"));
        appointment.setEntryTime(rst.getString("entryTime"));
        appointment.setExitTime(rst.getString("exitTime"));
        appointment.setApplyDate(rst.getTimestamp("applyDate"));
        appointment.setAuditStatus(rst.getInt("auditStatus"));
        appointment.setVisitorCount(rst.getInt("visitorCount"));
        appointment.setTransport(rst.getString("transport"));
        appointment.setVehicleInfo(rst.getString("vehicleInfo"));
        return appointment;
    }
}