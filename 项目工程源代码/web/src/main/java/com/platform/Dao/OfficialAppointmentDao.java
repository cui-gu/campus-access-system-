package com.platform.Dao;

import com.platform.model.OfficialAppointment;
import com.user.Util.SM4Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.*;
import java.util.ArrayList;
import java.util.Date;

public class OfficialAppointmentDao extends BaseDao {

    private static final Logger logger = LoggerFactory.getLogger(OfficialAppointmentDao.class);

    // 审核预约
    public boolean addHost(String appointmentId, String hostName,String tel) throws DaoException {
        String sql = "UPDATE official_appointments SET officialHost = ?,hostPhone = ? WHERE appointmentId = ?";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, hostName);
            pstmt.setString(2, tel);
            pstmt.setString(3, appointmentId);

            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException se) {
            se.printStackTrace();
            throw new DaoException("接待员设置失败: " + se.getMessage());
        }
    }

    // 分页查询公务预约列表（根据权限限制查询范围）
    public ArrayList<OfficialAppointment> searchOfficialAppointments(
            Date applyDate, Date appointmentDate, String campus,
            String unit, String applicantName, String idCard,
            String officialDepartment, String officialHost,
            Integer auditStatus, String currentUserRole, String currentUserDepartment, Boolean officalRight,
            int pageNum, int pageSize) throws DaoException {

        ArrayList<OfficialAppointment> appointmentList = new ArrayList<>();
        StringBuilder sqlBuilder = new StringBuilder("SELECT * FROM official_appointments WHERE 1=1");
        ArrayList<Object> params = new ArrayList<>();

        if (applyDate != null) {
            sqlBuilder.append(" AND `applyDate` = ?");
            params.add(new java.sql.Date(applyDate.getTime()));
        }

        if (appointmentDate != null) {
            sqlBuilder.append(" AND `appointmentDate` = ?");
            params.add(new java.sql.Date(appointmentDate.getTime()));
        }

        if (campus != null && !campus.isEmpty()) {
            sqlBuilder.append(" AND `campus` = ?");
            params.add(campus);
        }

        if (unit != null && !unit.isEmpty()) {
            sqlBuilder.append(" AND `unit` LIKE ?");
            params.add("%" + unit + "%");
        }

        if (applicantName != null && !applicantName.isEmpty()) {
            sqlBuilder.append(" AND `applicantName` LIKE ?");
            params.add("%" + applicantName + "%");
        }

        if (idCard != null && !idCard.isEmpty()) {
            try {
                // 使用 SM4Util 类的静态方法进行加密
                String encryptedIdCard = SM4Util.encrypt(idCard);
                sqlBuilder.append(" AND `idCard` LIKE ?");
                params.add("%" + encryptedIdCard + "%");
                logger.debug("身份证号加密成功，用于查询");
            } catch (Exception e) {
                logger.error("身份证号加密失败，查询条件将被忽略: {}", idCard, e);
                // 加密失败时，不添加该查询条件，避免影响整个查询
            }
        }

        if (officialDepartment != null && !officialDepartment.isEmpty()) {
            sqlBuilder.append(" AND `officialDepartment` = ?");
            params.add(officialDepartment);
        }

        if (officialHost != null && !officialHost.isEmpty()) {
            sqlBuilder.append(" AND `officialHost` = ?");
            params.add(officialHost);
        }

        if (auditStatus != null) {
            sqlBuilder.append(" AND `auditStatus` = ?");
            params.add(auditStatus);
        }

        // 没被授权的部门管理员只能查看本部门的预约
        if ("dept_admin".equals(currentUserRole) && !officalRight) {
            sqlBuilder.append(" AND `officialDepartment` = ?");
            params.add(currentUserDepartment);
        }

        sqlBuilder.append(" ORDER BY `applyDate` DESC");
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
                    OfficialAppointment appointment = mapResultSetToAppointment(rst);
                    appointmentList.add(appointment);
                }
            }
        } catch (SQLException se) {
            logger.error("分页查询公务预约失败: {}", se.getMessage(), se);
            throw new DaoException("分页查询公务预约失败: " + se.getMessage());
        }
        return appointmentList;
    }

    // 查询总记录数（参数与searchOfficialAppointments一致）
    public int getTotalCount(
            Date applyDate, Date appointmentDate, String campus,
            String unit, String applicantName, String idCard,
            String officialDepartment, String officialHost,
            Integer auditStatus, String currentUserRole, String currentUserDepartment, Boolean officalRight) throws DaoException {

        StringBuilder sqlBuilder = new StringBuilder("SELECT COUNT(*) FROM official_appointments WHERE 1=1");
        ArrayList<Object> params = new ArrayList<>();

        if (applyDate != null) {
            sqlBuilder.append(" AND `applyDate` = ?");
            params.add(new java.sql.Date(applyDate.getTime()));
        }

        if (appointmentDate != null) {
            sqlBuilder.append(" AND `appointmentDate` = ?");
            params.add(new java.sql.Date(appointmentDate.getTime()));
        }

        if (campus != null && !campus.isEmpty()) {
            sqlBuilder.append(" AND `campus` = ?");
            params.add(campus);
        }

        if (unit != null && !unit.isEmpty()) {
            sqlBuilder.append(" AND `unit` LIKE ?");
            params.add("%" + unit + "%");
        }

        if (applicantName != null && !applicantName.isEmpty()) {
            sqlBuilder.append(" AND `applicantName` LIKE ?");
            params.add("%" + applicantName + "%");
        }

        if (idCard != null && !idCard.isEmpty()) {
            try {
                // 使用 SM4Util 类的静态方法进行加密
                String encryptedIdCard = SM4Util.encrypt(idCard);
                sqlBuilder.append(" AND `idCard` LIKE ?");
                params.add("%" + encryptedIdCard + "%");
                logger.debug("身份证号加密成功，用于统计总数");
            } catch (Exception e) {
                logger.error("身份证号加密失败，查询条件将被忽略: {}", idCard, e);
                // 加密失败时，不添加该查询条件，避免影响整个查询
            }
        }

        if (officialDepartment != null && !officialDepartment.isEmpty()) {
            sqlBuilder.append(" AND `officialDepartment` = ?");
            params.add(officialDepartment);
        }

        if (officialHost != null && !officialHost.isEmpty()) {
            sqlBuilder.append(" AND `officialHost` = ?");
            params.add(officialHost);
        }

        if (auditStatus != null) {
            sqlBuilder.append(" AND `auditStatus` = ?");
            params.add(auditStatus);
        }

        // 权限过滤：与search方法保持一致
        if ("dept_admin".equals(currentUserRole) && !officalRight) {
            sqlBuilder.append(" AND `officialDepartment` = ?");
            params.add(currentUserDepartment);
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
    public OfficialAppointment getAppointmentById(String appointmentId) throws DaoException {
        String sql = "SELECT * FROM official_appointments WHERE `appointmentId` = ?";
        OfficialAppointment appointment = null;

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

    // 审核预约
    public boolean auditAppointment(String appointmentId, int auditStatus) throws DaoException {
        String sql = "UPDATE official_appointments SET `auditStatus` = ? WHERE `appointmentId` = ?";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, auditStatus);
            pstmt.setString(2, appointmentId);

            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException se) {
            se.printStackTrace();
            throw new DaoException("审核预约失败: " + se.getMessage());
        }
    }

    // 按申请月度统计预约次数（添加 officalRight 参数）
    public int countAppointmentsByApplyMonth(
            String yearMonth, String campus, String officialDepartment,
            String currentUserRole, String currentUserDepartment, Boolean officalRight) throws DaoException {

        StringBuilder sqlBuilder = new StringBuilder("SELECT COUNT(*) FROM official_appointments WHERE 1=1");
        ArrayList<Object> params = new ArrayList<>();

        if (yearMonth != null && !yearMonth.isEmpty()) {
            sqlBuilder.append(" AND DATE_FORMAT(`applyDate`, '%Y-%m') = ?");
            params.add(yearMonth);
        }

        if (campus != null && !campus.isEmpty()) {
            sqlBuilder.append(" AND `campus` = ?");
            params.add(campus);
        }

        if (officialDepartment != null && !officialDepartment.isEmpty()) {
            sqlBuilder.append(" AND `officialDepartment` = ?");
            params.add(officialDepartment);
        }

        // 权限过滤：部门管理员且无权限时限制本部门
        if ("dept_admin".equals(currentUserRole) && !officalRight) {
            sqlBuilder.append(" AND `officialDepartment` = ?");
            params.add(currentUserDepartment);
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
            throw new DaoException("按申请月度统计预约次数失败: " + se.getMessage());
        }
        return 0;
    }

    // 按申请月度统计预约人次（添加 officalRight 参数）
    public int countPersonsByApplyMonth(
            String yearMonth, String campus, String officialDepartment,
            String currentUserRole, String currentUserDepartment, Boolean officalRight) throws DaoException {

        StringBuilder sqlBuilder = new StringBuilder("SELECT SUM(`visitorCount`) FROM official_appointments WHERE 1=1");
        ArrayList<Object> params = new ArrayList<>();

        if (yearMonth != null && !yearMonth.isEmpty()) {
            sqlBuilder.append(" AND DATE_FORMAT(`applyDate`, '%Y-%m') = ?");
            params.add(yearMonth);
        }

        if (campus != null && !campus.isEmpty()) {
            sqlBuilder.append(" AND `campus` = ?");
            params.add(campus);
        }

        if (officialDepartment != null && !officialDepartment.isEmpty()) {
            sqlBuilder.append(" AND `officialDepartment` = ?");
            params.add(officialDepartment);
        }

        // 权限过滤：部门管理员且无权限时限制本部门
        if ("dept_admin".equals(currentUserRole) && !officalRight) {
            sqlBuilder.append(" AND `officialDepartment` = ?");
            params.add(currentUserDepartment);
        }

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sqlBuilder.toString())) {

            for (int i = 0; i < params.size(); i++) {
                pstmt.setObject(i + 1, params.get(i));
            }

            try (ResultSet rst = pstmt.executeQuery()) {
                if (rst.next()) {
                    int sum = rst.getInt(1);
                    return rst.wasNull() ? 0 : sum;
                }
            }
        } catch (SQLException se) {
            se.printStackTrace();
            throw new DaoException("按申请月度统计预约人次失败: " + se.getMessage());
        }
        return 0;
    }

    // 按预约月度统计预约次数（添加 officalRight 参数）
    public int countAppointmentsByAppointmentMonth(
            String yearMonth, String campus, String officialDepartment,
            String currentUserRole, String currentUserDepartment, Boolean officalRight) throws DaoException {

        StringBuilder sqlBuilder = new StringBuilder("SELECT COUNT(*) FROM official_appointments WHERE 1=1");
        ArrayList<Object> params = new ArrayList<>();

        if (yearMonth != null && !yearMonth.isEmpty()) {
            sqlBuilder.append(" AND DATE_FORMAT(`appointmentDate`, '%Y-%m') = ?");
            params.add(yearMonth);
        }

        if (campus != null && !campus.isEmpty()) {
            sqlBuilder.append(" AND `campus` = ?");
            params.add(campus);
        }

        if (officialDepartment != null && !officialDepartment.isEmpty()) {
            sqlBuilder.append(" AND `officialDepartment` = ?");
            params.add(officialDepartment);
        }

        // 权限过滤：部门管理员且无权限时限制本部门
        if ("dept_admin".equals(currentUserRole) && !officalRight) {
            sqlBuilder.append(" AND `officialDepartment` = ?");
            params.add(currentUserDepartment);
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
            throw new DaoException("按预约月度统计预约次数失败: " + se.getMessage());
        }
        return 0;
    }

    // 按预约月度统计预约人次（添加 officalRight 参数）
    public int countPersonsByAppointmentMonth(
            String yearMonth, String campus, String officialDepartment,
            String currentUserRole, String currentUserDepartment, Boolean officalRight) throws DaoException {

        StringBuilder sqlBuilder = new StringBuilder("SELECT SUM(`visitorCount`) FROM official_appointments WHERE 1=1");
        ArrayList<Object> params = new ArrayList<>();

        if (yearMonth != null && !yearMonth.isEmpty()) {
            sqlBuilder.append(" AND DATE_FORMAT(`appointmentDate`, '%Y-%m') = ?");
            params.add(yearMonth);
        }

        if (campus != null && !campus.isEmpty()) {
            sqlBuilder.append(" AND `campus` = ?");
            params.add(campus);
        }

        if (officialDepartment != null && !officialDepartment.isEmpty()) {
            sqlBuilder.append(" AND `officialDepartment` = ?");
            params.add(officialDepartment);
        }

        // 权限过滤：部门管理员且无权限时限制本部门
        if ("dept_admin".equals(currentUserRole) && !officalRight) {
            sqlBuilder.append(" AND `officialDepartment` = ?");
            params.add(currentUserDepartment);
        }

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sqlBuilder.toString())) {

            for (int i = 0; i < params.size(); i++) {
                pstmt.setObject(i + 1, params.get(i));
            }

            try (ResultSet rst = pstmt.executeQuery()) {
                if (rst.next()) {
                    int sum = rst.getInt(1);
                    return rst.wasNull() ? 0 : sum;
                }
            }
        } catch (SQLException se) {
            se.printStackTrace();
            throw new DaoException("按预约月度统计预约人次失败: " + se.getMessage());
        }
        return 0;
    }

    // 按校区统计预约次数（添加 officalRight 参数）
    public ArrayList<CampusAppointmentCount> countAppointmentsByCampus(
            String yearMonth, String officialDepartment, String currentUserRole,
            String currentUserDepartment, Boolean officalRight) throws DaoException {

        ArrayList<CampusAppointmentCount> result = new ArrayList<>();
        StringBuilder sqlBuilder = new StringBuilder("SELECT `campus`, COUNT(*) as count FROM official_appointments WHERE 1=1");
        ArrayList<Object> params = new ArrayList<>();

        if (yearMonth != null && !yearMonth.isEmpty()) {
            sqlBuilder.append(" AND DATE_FORMAT(`appointmentDate`, '%Y-%m') = ?");
            params.add(yearMonth);
        }

        if (officialDepartment != null && !officialDepartment.isEmpty()) {
            sqlBuilder.append(" AND `officialDepartment` = ?");
            params.add(officialDepartment);
        }

        // 权限过滤：部门管理员且无权限时限制本部门
        if ("dept_admin".equals(currentUserRole) && !officalRight) {
            sqlBuilder.append(" AND `officialDepartment` = ?");
            params.add(currentUserDepartment);
        }

        sqlBuilder.append(" GROUP BY `campus`");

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
    // 按校区统计预约人次
    public int countPersonsByCampus(
            String yearMonth, String officialDepartment,
            String currentUserRole, String currentUserDepartment, Boolean officalRight) throws DaoException {

        StringBuilder sqlBuilder = new StringBuilder("SELECT SUM(`visitorCount`) FROM official_appointments WHERE 1=1");
        ArrayList<Object> params = new ArrayList<>();

        if (yearMonth != null && !yearMonth.isEmpty()) {
            sqlBuilder.append(" AND DATE_FORMAT(`appointmentDate`, '%Y-%m') = ?");
            params.add(yearMonth);
        }

        if (officialDepartment != null && !officialDepartment.isEmpty()) {
            sqlBuilder.append(" AND `officialDepartment` = ?");
            params.add(officialDepartment);
        }

        // 权限过滤
        if ("dept_admin".equals(currentUserRole) && !officalRight) {
            sqlBuilder.append(" AND `officialDepartment` = ?");
            params.add(currentUserDepartment);
        }

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sqlBuilder.toString())) {

            for (int i = 0; i < params.size(); i++) {
                pstmt.setObject(i + 1, params.get(i));
            }

            try (ResultSet rst = pstmt.executeQuery()) {
                if (rst.next()) {
                    int sum = rst.getInt(1);
                    return rst.wasNull() ? 0 : sum;
                }
            }
        } catch (SQLException se) {
            se.printStackTrace();
            throw new DaoException("按校区统计预约人次失败: " + se.getMessage());
        }
        return 0;
    }


    // 按公务访问部门统计预约次数（添加 officalRight 参数）
    public ArrayList<DepartmentAppointmentCount> countAppointmentsByDepartment(
            String yearMonth, String campus, String currentUserRole,
            String currentUserDepartment, Boolean officalRight) throws DaoException {

        ArrayList<DepartmentAppointmentCount> result = new ArrayList<>();
        StringBuilder sqlBuilder = new StringBuilder("SELECT `officialDepartment`, COUNT(*) as count FROM official_appointments WHERE 1=1");
        ArrayList<Object> params = new ArrayList<>();

        if (yearMonth != null && !yearMonth.isEmpty()) {
            sqlBuilder.append(" AND DATE_FORMAT(`appointmentDate`, '%Y-%m') = ?");
            params.add(yearMonth);
        }

        if (campus != null && !campus.isEmpty()) {
            sqlBuilder.append(" AND `campus` = ?");
            params.add(campus);
        }

        // 权限过滤：部门管理员且无权限时限制本部门
        if ("dept_admin".equals(currentUserRole) && !officalRight) {
            sqlBuilder.append(" AND `officialDepartment` = ?");
            params.add(currentUserDepartment);
        }

        sqlBuilder.append(" GROUP BY `officialDepartment`");

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sqlBuilder.toString())) {

            for (int i = 0; i < params.size(); i++) {
                pstmt.setObject(i + 1, params.get(i));
            }

            try (ResultSet rst = pstmt.executeQuery()) {
                while (rst.next()) {
                    String department = rst.getString("officialDepartment");
                    int count = rst.getInt("count");
                    result.add(new DepartmentAppointmentCount(department, count));
                }
            }
        } catch (SQLException se) {
            se.printStackTrace();
            throw new DaoException("按部门统计预约失败: " + se.getMessage());
        }
        return result;
    }
    // 按部门统计预约人次
    public int countPersonsByDepartment(
            String yearMonth, String campus,
            String currentUserRole, String currentUserDepartment, Boolean officalRight) throws DaoException {

        StringBuilder sqlBuilder = new StringBuilder("SELECT SUM(`visitorCount`) FROM official_appointments WHERE 1=1");
        ArrayList<Object> params = new ArrayList<>();

        if (yearMonth != null && !yearMonth.isEmpty()) {
            sqlBuilder.append(" AND DATE_FORMAT(`appointmentDate`, '%Y-%m') = ?");
            params.add(yearMonth);
        }

        if (campus != null && !campus.isEmpty()) {
            sqlBuilder.append(" AND `campus` = ?");
            params.add(campus);
        }

        // 权限过滤
        if ("dept_admin".equals(currentUserRole) && !officalRight) {
            sqlBuilder.append(" AND `officialDepartment` = ?");
            params.add(currentUserDepartment);
        }

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sqlBuilder.toString())) {

            for (int i = 0; i < params.size(); i++) {
                pstmt.setObject(i + 1, params.get(i));
            }

            try (ResultSet rst = pstmt.executeQuery()) {
                if (rst.next()) {
                    int sum = rst.getInt(1);
                    return rst.wasNull() ? 0 : sum;
                }
            }
        } catch (SQLException se) {
            se.printStackTrace();
            throw new DaoException("按部门统计预约人次失败: " + se.getMessage());
        }
        return 0;
    }

    // 内部类：校区统计结果
    public static class CampusAppointmentCount {
        private String campus;
        private int count;

        public CampusAppointmentCount(String campus, int count) {
            this.campus = campus;
            this.count = count;
        }

        public String getCampus() { return campus; }
        public int getCount() { return count; }
    }

    // 内部类：部门统计结果
    public static class DepartmentAppointmentCount {
        private String department;
        private int count;

        public DepartmentAppointmentCount(String department, int count) {
            this.department = department;
            this.count = count;
        }

        public String getDepartment() { return department; }
        public int getCount() { return count; }
    }

    private OfficialAppointment mapResultSetToAppointment(ResultSet rst) throws SQLException {
        OfficialAppointment appointment = new OfficialAppointment();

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
        appointment.setVehicleInfo(rst.getString("vehicleInfo"));
        appointment.setTransport(rst.getString("transport"));
        appointment.setOfficialDepartment(rst.getString("officialDepartment"));
        appointment.setOfficialHost(rst.getString("officialHost"));
        appointment.setOfficialReason(rst.getString("officialReason"));

        return appointment;
    }
}