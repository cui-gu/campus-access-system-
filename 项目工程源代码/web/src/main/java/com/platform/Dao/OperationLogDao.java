package com.platform.Dao;

import com.platform.model.OperationLog;
import java.sql.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class OperationLogDao extends BaseDao {
    private BaseDao baseDao = new BaseDao();


    public void insertLog(String userId, String username, String operationType, String operationContent, String ipAddress, String userAgent, long executionTime, String result, String errorMessage) throws DaoException {
        String sql = "INSERT INTO operation_log (user_id, username, operation_type, operation_content, ip_address, user_agent, operation_time, execution_time, result, error_message) VALUES (?,?,?,?,?,?,?,?,?,?)";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, userId);
            pstmt.setString(2, username);
            pstmt.setString(3, operationType);
            pstmt.setString(4, operationContent);
            pstmt.setString(5, ipAddress);
            pstmt.setString(6, userAgent);
            pstmt.setTimestamp(7, new Timestamp(System.currentTimeMillis()));
            pstmt.setLong(8, executionTime);
            pstmt.setString(9, result);
            pstmt.setString(10, errorMessage);
            pstmt.executeUpdate();
        } catch (SQLException se) {
            se.printStackTrace();
            throw new DaoException("插入操作日志失败: " + se.getMessage());
        }
    }

    public List<OperationLog> searchOperationLogs(String userId, String username, String operationType,
                                                  Date startTime, Date endTime, String result,
                                                  int pageNum, int pageSize) throws DaoException {
        List<OperationLog> logList = new ArrayList<>();
        StringBuilder sql = new StringBuilder("SELECT * FROM operation_log WHERE 1=1");
        List<Object> params = new ArrayList<>();

        if (userId != null && !userId.isEmpty()) {
            sql.append(" AND user_id = ?");
            params.add(userId);
        }

        if (username != null && !username.isEmpty()) {
            sql.append(" AND username LIKE ?");
            params.add("%" + username + "%");
        }

        if (operationType != null && !operationType.isEmpty()) {
            sql.append(" AND operation_type = ?");
            params.add(operationType);
        }

        if (startTime != null) {
            sql.append(" AND operation_time >= ?");
            params.add(new Timestamp(startTime.getTime()));
        }

        if (endTime != null) {
            sql.append(" AND operation_time <= ?");
            params.add(new Timestamp(endTime.getTime()));
        }

        if (result != null && !result.isEmpty()) {
            sql.append(" AND result = ?");
            params.add(result);
        }

        sql.append(" ORDER BY operation_time DESC");
        sql.append(" LIMIT ? OFFSET ?");
        params.add(pageSize);
        params.add((pageNum - 1) * pageSize);

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql.toString())) {

            for (int i = 0; i < params.size(); i++) {
                pstmt.setObject(i + 1, params.get(i));
            }

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    logList.add(mapToOperationLog(rs));
                }
            }
        } catch (SQLException se) {
            se.printStackTrace();
            throw new DaoException("查询操作日志失败: " + se.getMessage());
        }

        return logList;
    }

    public int getTotalCount(String userId, String username, String operationType,
                             Date startTime, Date endTime, String result) throws DaoException {
        StringBuilder sql = new StringBuilder("SELECT COUNT(*) FROM operation_log WHERE 1=1");
        List<Object> params = new ArrayList<>();

        if (userId != null && !userId.isEmpty()) {
            sql.append(" AND user_id = ?");
            params.add(userId);
        }

        if (username != null && !username.isEmpty()) {
            sql.append(" AND username LIKE ?");
            params.add("%" + username + "%");
        }

        if (operationType != null && !operationType.isEmpty()) {
            sql.append(" AND operation_type = ?");
            params.add(operationType);
        }

        if (startTime != null) {
            sql.append(" AND operation_time >= ?");
            params.add(new Timestamp(startTime.getTime()));
        }

        if (endTime != null) {
            sql.append(" AND operation_time <= ?");
            params.add(new Timestamp(endTime.getTime()));
        }

        if (result != null && !result.isEmpty()) {
            sql.append(" AND result = ?");
            params.add(result);
        }

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql.toString())) {

            for (int i = 0; i < params.size(); i++) {
                pstmt.setObject(i + 1, params.get(i));
            }

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        } catch (SQLException se) {
            se.printStackTrace();
            throw new DaoException("获取操作日志总数失败: " + se.getMessage());
        }

        return 0;
    }

    public OperationLog getOperationLogById(Long logId) throws DaoException {
        String sql = "SELECT * FROM operation_log WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setLong(1, logId);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapToOperationLog(rs);
                }
            }
        } catch (SQLException se) {
            se.printStackTrace();
            throw new DaoException("获取操作日志详情失败: " + se.getMessage());
        }

        return null;
    }

    private OperationLog mapToOperationLog(ResultSet rs) throws SQLException {
        OperationLog log = new OperationLog();
        log.setId(rs.getLong("id"));
        log.setUserId(rs.getString("user_id"));
        log.setUsername(rs.getString("username"));
        log.setOperationType(rs.getString("operation_type"));
        log.setOperationContent(rs.getString("operation_content"));
        log.setIpAddress(rs.getString("ip_address"));
        log.setUserAgent(rs.getString("user_agent"));
        log.setOperationTime(rs.getTimestamp("operation_time"));
        log.setExecutionTime(rs.getLong("execution_time"));
        log.setResult(rs.getString("result"));
        log.setErrorMessage(rs.getString("error_message"));
        return log;
    }
}