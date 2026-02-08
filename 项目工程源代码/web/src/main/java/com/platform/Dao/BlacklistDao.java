package com.platform.Dao;

import com.platform.model.Blacklist;
import com.platform.model.BlacklistStatistics;
import com.user.Util.SM4Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

public class BlacklistDao extends BaseDao {
    private static final Logger logger = (Logger) LoggerFactory.getLogger(BlacklistDao.class);


    // 添加到黑名单（自动设置当前时间）
    public boolean addToBlacklist(Blacklist blacklist) throws DaoException {
        String sql = "INSERT INTO blacklist (user_id, user_name, reason, create_time) VALUES (?, ?, ?, NOW())";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, SM4Util.encrypt(blacklist.getUserId()));
            pstmt.setString(2, blacklist.getUserName());
            pstmt.setString(3, blacklist.getReason());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new DaoException("添加黑名单失败: " + e.getMessage());
        }
    }

    // 根据具体条件分页查询黑名单（修改为接受具体参数）
    // 根据具体条件分页查询黑名单（修改为接受具体参数）
    public List<Blacklist> getBlacklistByPage(
            String userId, String userName, String reasonKeyword,
            Date startDate, Date endDate, int page, int pageSize) throws DaoException {
        List<Blacklist> list = new ArrayList<>();
        StringBuilder sql = new StringBuilder("SELECT * FROM blacklist WHERE 1=1");
        List<Object> params = new ArrayList<>();

        // 添加查询条件
        if (userId != null && !userId.isEmpty()) {
            try {
                // 使用 SM4Util 类的静态方法进行加密
                String encryptedIdCard = SM4Util.encrypt(userId);
                sql.append(" AND user_id = ?");
                params.add(encryptedIdCard); // 修正：去掉 % 通配符，精确匹配
                logger.debug("身份证号加密成功，用于查询");
            } catch (Exception e) {
                logger.error("身份证号加密失败，查询条件将被忽略: {}", userId, e);
                // 加密失败时，不添加该查询条件，避免影响整个查询
            }
        }

        if (userName != null && !userName.isEmpty()) {
            sql.append(" AND user_name LIKE ?");
            params.add("%" + userName + "%");
        }

        if (reasonKeyword != null && !reasonKeyword.isEmpty()) {
            sql.append(" AND reason LIKE ?");
            params.add("%" + reasonKeyword + "%");
        }

        if (startDate != null) {
            sql.append(" AND create_time >= ?");
            params.add(startDate);
        }

        if (endDate != null) {
            sql.append(" AND create_time <= ?");
            params.add(endDate);
        }

        // 添加排序和分页
        sql.append(" ORDER BY create_time DESC LIMIT ?, ?");
        params.add((page - 1) * pageSize);
        params.add(pageSize);

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql.toString())) {

            // 设置参数
            for (int i = 0; i < params.size(); i++) {
                pstmt.setObject(i + 1, params.get(i));
            }

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Blacklist item = new Blacklist();
                    item.setId(rs.getInt("id"));

                    // 身份证号解密（增强健壮性）
                    String encryptedIdCard = rs.getString("user_id");
                    if (encryptedIdCard != null && !encryptedIdCard.isEmpty()) {
                        try {
                            String decryptedIdCard = SM4Util.decrypt(encryptedIdCard);
                            item.setUserId(decryptedIdCard);
                        } catch (Exception e) {
                            logger.error("身份证号解密失败，使用加密值替代: {}", encryptedIdCard, e);
                            item.setUserId("解密失败"); // 或者保留加密值
                        }
                    } else {
                        item.setUserId("无身份证号");
                    }

                    item.setUserName(rs.getString("user_name"));
                    item.setReason(rs.getString("reason"));
                    item.setCreateTime(rs.getTimestamp("create_time"));
                    list.add(item);
                }
            }
        } catch (SQLException e) {
            throw new DaoException("查询黑名单失败: " + e.getMessage());
        }
        return list;
    }


    // 获取符合条件的记录总数（修改为接受具体参数）
    public int getTotalCount(
            String userId, String userName, String reasonKeyword,
            Date startDate, Date endDate) throws DaoException {
        StringBuilder sql = new StringBuilder("SELECT COUNT(*) FROM blacklist WHERE 1=1");
        List<Object> params = new ArrayList<>();

        // 添加查询条件
        if (userId != null && !userId.isEmpty()) {
            try {
                // 使用 SM4Util 类的静态方法进行加密
                String encryptedIdCard = SM4Util.encrypt(userId);
                sql.append(" AND user_id = ?");
                params.add("%" + encryptedIdCard + "%");
                logger.debug("身份证号加密成功，用于查询");
            } catch (Exception e) {
                logger.error("身份证号加密失败，查询条件将被忽略: {}", userId, e);
                // 加密失败时，不添加该查询条件，避免影响整个查询
            }
        }

        if (userName != null && !userName.isEmpty()) {
            sql.append(" AND user_name LIKE ?");
            params.add("%" + userName + "%");
        }

        if (reasonKeyword != null && !reasonKeyword.isEmpty()) {
            sql.append(" AND reason LIKE ?");
            params.add("%" + reasonKeyword + "%");
        }

        if (startDate != null) {
            sql.append(" AND create_time >= ?");
            params.add(startDate);
        }

        if (endDate != null) {
            sql.append(" AND create_time <= ?");
            params.add(endDate);
        }

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql.toString())) {

            // 设置参数
            for (int i = 0; i < params.size(); i++) {
                pstmt.setObject(i + 1, params.get(i));
            }

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            throw new DaoException("查询记录总数失败: " + e.getMessage());
        }
        return 0;
    }

    // 从黑名单移除
    public boolean removeFromBlacklist(int id) throws DaoException {
        String sql = "DELETE FROM blacklist WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new DaoException("移除黑名单失败: " + e.getMessage());
        }
    }
    public boolean isUserInBlacklist(String encryptedIdCard) throws DaoException {
        String sql = "SELECT COUNT(*) FROM blacklist WHERE user_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, encryptedIdCard);
            try (ResultSet rs = pstmt.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            throw new DaoException("查询黑名单失败: " + e.getMessage());
        }
    }
    // 添加ID重排功能
    public void renumberBlacklist() throws DaoException {
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            // 使用窗口函数ROW_NUMBER()重排ID
            stmt.executeUpdate("SET @count = 0;");
            stmt.executeUpdate("UPDATE blacklist b1 JOIN (SELECT id, (@count := @count + 1) as new_id FROM blacklist ORDER BY id) b2 ON b1.id = b2.id SET b1.id = b2.new_id;");
        } catch (SQLException e) {
            throw new DaoException("ID重排失败: " + e.getMessage());
        }
    }
    // 获取黑名单统计数据
    public BlacklistStatistics getBlacklistStatistics() throws DaoException {
        BlacklistStatistics stats = new BlacklistStatistics();
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            conn = getConnection();
            conn.setAutoCommit(false); // 开启事务

            // 1. 获取黑名单总数
            String totalCountSql = "SELECT COUNT(*) as total FROM blacklist";
            stmt = conn.createStatement();
            rs = stmt.executeQuery(totalCountSql);
            if (rs.next()) {
                stats.setTotalCount(rs.getInt("total"));
            }
            rs.close();
            stmt.close();

            // 2. 获取今日新增数量
            String today = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
            String todaySql = "SELECT COUNT(*) as today_cnt FROM blacklist WHERE DATE(create_time) = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(todaySql)) {
                pstmt.setString(1, today);
                rs = pstmt.executeQuery();
                if (rs.next()) {
                    stats.setTodayIncrease(rs.getInt("today_cnt"));
                }
                rs.close();
            }

            // 3. 获取主要拉黑原因及占比
            String topReasonSql = "SELECT reason, COUNT(*) as cnt, " +
                    "ROUND(COUNT(*) * 100.0 / (SELECT COUNT(*) FROM blacklist), 1) as percent " +
                    "FROM blacklist GROUP BY reason ORDER BY cnt DESC LIMIT 1";
            stmt = conn.createStatement();
            rs = stmt.executeQuery(topReasonSql);
            if (rs.next()) {
                stats.setTopReason(rs.getString("reason"));
                stats.setTopReasonPercent(rs.getDouble("percent"));
            } else {
                stats.setTopReason("无记录");
                stats.setTopReasonPercent(0);
            }

            conn.commit(); // 提交事务

        } catch (SQLException e) {
            // 回滚事务
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            throw new DaoException("获取统计数据失败: " + e.getMessage());
        } finally {
            // 关闭资源
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return stats;
    }
    public int getBlacklistCountByDate(String date) throws DaoException {
        String sql = "SELECT COUNT(*) FROM blacklist WHERE DATE(create_time) = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, date);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            throw new DaoException("查询指定日期黑名单数量失败: " + e.getMessage());
        }
        return 0;
    }
    // 根据ID查询黑名单记录
    public Blacklist getById(int id) throws DaoException {
        String sql = "SELECT * FROM blacklist WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Blacklist item = new Blacklist();
                    item.setId(rs.getInt("id"));
                    item.setUserId(rs.getString("user_id"));
                    item.setUserName(rs.getString("user_name"));
                    item.setReason(rs.getString("reason"));
                    item.setCreateTime(rs.getTimestamp("create_time"));
                    return item;
                }
            }
        } catch (SQLException e) {
            throw new DaoException("查询黑名单记录失败: " + e.getMessage());
        }
        return null;
    }

    // 批量从黑名单移除
    public boolean batchRemoveFromBlacklist(List<Integer> ids) throws DaoException {
        if (ids == null || ids.isEmpty()) {
            return true;
        }

        StringBuilder sql = new StringBuilder("DELETE FROM blacklist WHERE id IN (");
        for (int i = 0; i < ids.size(); i++) {
            sql.append("?,");
        }
        sql.deleteCharAt(sql.length() - 1); // 移除最后一个逗号
        sql.append(")");

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql.toString())) {

            for (int i = 0; i < ids.size(); i++) {
                pstmt.setInt(i + 1, ids.get(i));
            }

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new DaoException("批量移除黑名单失败: " + e.getMessage());
        }
    }
}