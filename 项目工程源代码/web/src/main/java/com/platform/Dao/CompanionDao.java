package com.platform.Dao;

import com.platform.model.Companion;
import com.user.Util.SM4Util; // 引入 SM4Util 类
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CompanionDao extends BaseDao {

    // 根据社会预约ID查询所有随行人员（与之前逻辑一致）
    public List<Companion> getCompanionsBySocialAppointmentId(String appointmentId) throws DaoException {
        List<Companion> companions = new ArrayList<>();
        String sql = "SELECT * FROM social_companions WHERE appointment_id = ?";

        try (Connection conn = getConnection(); // 使用BaseDao中的getConnection()
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, appointmentId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Companion companion = new Companion();
                    companion.setId(rs.getInt("id"));
                    companion.setAppointmentId(rs.getString("appointment_id"));
                    companion.setName(rs.getString("name"));
                    // 解密身份证号
                    String encryptedIdCard = rs.getString("id_card");
                    String decryptedIdCard = SM4Util.decrypt(encryptedIdCard);
                    companion.setIdCard(decryptedIdCard);
                    companion.setPhone(rs.getString("phone"));
                    companions.add(companion);
                }
            }
        } catch (SQLException se) {
            se.printStackTrace();
        }

        return companions;
    }

    // 根据公务预约ID查询所有随行人员（与之前逻辑一致）
    public List<Companion> getCompanionsByOfficialAppointmentId(String appointmentId) throws DaoException {
        List<Companion> companions = new ArrayList<>();
        String sql = "SELECT * FROM official_companions WHERE appointment_id = ?";

        try (Connection conn = getConnection(); // 使用BaseDao中的getConnection()
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, appointmentId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Companion companion = new Companion();
                    companion.setId(rs.getInt("id"));
                    companion.setAppointmentId(rs.getString("appointment_id"));
                    companion.setName(rs.getString("name"));
                    // 解密身份证号
                    String encryptedIdCard = rs.getString("id_card");
                    String decryptedIdCard = SM4Util.decrypt(encryptedIdCard);
                    companion.setIdCard(decryptedIdCard);
                    companion.setPhone(rs.getString("phone"));
                    companions.add(companion);
                }
            }
        } catch (SQLException se) {
            se.printStackTrace();
        }

        return companions;
    }
}