package com.platform.Dao;

import com.platform.model.OtherAdmin;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Security;
import java.sql.*;
import java.util.ArrayList;

public class OtherAdminDao extends BaseDao {

    //增加
    public boolean addOtherAdmin(OtherAdmin otherAdmin) throws DaoException{
        String sql="insert into admins values(?,?,?,?,?,?,?,?)";
        try(Connection conn=getConnection();
            PreparedStatement pstmt =conn.prepareStatement(sql))
        {
            pstmt.setString(1,otherAdmin.getName());
            pstmt.setString(2,otherAdmin.getNickname());
            String Sm3Password=sm3(otherAdmin.getPassword());
            pstmt.setString(3,Sm3Password);
            pstmt.setString(4,null);
            pstmt.setString(5,otherAdmin.getTelephone());
            pstmt.setBoolean(6, false);
            pstmt.setBoolean(7, false);
            pstmt.setString(8, otherAdmin.getRole()); // 新增
            pstmt.executeUpdate();
            return true;
        }catch(SQLException se){
            se.printStackTrace();
            return false;
        }
    }
    //查询所有部门管理员
    public ArrayList<OtherAdmin> findallOtherAdmin()throws DaoException {
        ArrayList<OtherAdmin> OtherAdminlist = new ArrayList<OtherAdmin>();
        String sql = "SELECT * FROM admins WHERE role <> 'dept_admin'";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rst = pstmt.executeQuery()) {
            while (rst.next()) {
                OtherAdmin otherAdmin = new OtherAdmin();
                otherAdmin.setName(rst.getString("name"));
                otherAdmin.setNickname(rst.getString("Nickname"));
                otherAdmin.setDeptName(rst.getString("DeptName"));
                otherAdmin.setTelephone(rst.getString("Telephone"));
                otherAdmin.setSocialRight(rst.getBoolean("socialRight"));
                otherAdmin.setOfficalRight(rst.getBoolean("officalRight"));
                otherAdmin.setRole(rst.getString("role"));
                OtherAdminlist.add(otherAdmin);
            }
            return OtherAdminlist;
        } catch (SQLException se) {
            se.printStackTrace();
            return null;
        }
    }
    //修改
    public boolean editOtherAdmin(OtherAdmin otherAdmin) throws DaoException{
        String sql = "UPDATE admins SET name = ?, nickname = ?,telephone=?,role=? WHERE nickname = ?";
        try(Connection conn=getConnection();
            PreparedStatement pstmt =conn.prepareStatement(sql))
        {
            pstmt.setString(1, otherAdmin.getName());
            pstmt.setString(2, otherAdmin.getNickname());
            pstmt.setString(3, otherAdmin.getTelephone());
            pstmt.setString(4, otherAdmin.getRole());
            pstmt.setString(5, otherAdmin.getNickname());

            pstmt.executeUpdate();
            return true;
        }catch(SQLException se){
            se.printStackTrace();
            return false;
        }
    }
    //删除
    public boolean delOtherAdmin(String nickname) throws DaoException{
        String sql = "DELETE FROM admins WHERE nickname = ?";
        try(Connection conn=getConnection();
            PreparedStatement pstmt =conn.prepareStatement(sql))
        {
            pstmt.setString(1, nickname);
            // 执行删除操作
            pstmt.executeUpdate();
            return true;
        }catch(SQLException se){
            se.printStackTrace();
            return false;
        }
    }
    //通过ID查找
    public OtherAdmin findbyNickname(String nickname) throws DaoException{
        String sql="select * from admins where nickname =? AND role <> 'dept_admin'";
        OtherAdmin otherAdmin=new OtherAdmin();
        try(Connection conn=getConnection();
            PreparedStatement pstmt=conn.prepareStatement(sql)){
            pstmt.setString(1,nickname);
            try(ResultSet rst=pstmt.executeQuery()){
                if(rst.next()){
                    otherAdmin.setName(rst.getString("name"));
                    otherAdmin.setNickname(rst.getString("nickname"));
                    otherAdmin.setDeptName(rst.getString("deptName"));
                    otherAdmin.setTelephone(rst.getString("telephone"));
                    otherAdmin.setSocialRight(rst.getBoolean("socialRight"));
                    otherAdmin.setOfficalRight(rst.getBoolean("officalRight"));
                    otherAdmin.setRole(rst.getString("role"));
                }
            }
        }catch(SQLException se){
            return null;
        }
        return otherAdmin;
    }
    //模糊查找
    public ArrayList<OtherAdmin> findByFuzzyName(String keyword) throws DaoException {
        ArrayList<OtherAdmin> result = new ArrayList<>();
        String sql = "SELECT * FROM admins WHERE (name LIKE ? OR nickname LIKE ?) AND role <> 'dept_admin'";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // 设置模糊查询参数，例如搜索"张"会匹配所有包含"张"的记录
            pstmt.setString(1, "%" + keyword + "%");
            pstmt.setString(2, "%" + keyword + "%");

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    OtherAdmin admin = new OtherAdmin();
                    admin.setName(rs.getString("name"));
                    admin.setNickname(rs.getString("nickname"));
                    admin.setTelephone(rs.getString("telephone"));
                    admin.setSocialRight(rs.getBoolean("socialRight"));
                    admin.setOfficalRight(rs.getBoolean("officalRight"));
                    admin.setRole(rs.getString("role")); // 新增
                    result.add(admin);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return result;
    }
    // SM3 加密方法
    private String sm3(String input) {
        try {
            Security.addProvider(new BouncyCastleProvider());
            MessageDigest digest = MessageDigest.getInstance("SM3", "BC");
            byte[] hashBytes = digest.digest(input.getBytes(StandardCharsets.UTF_8));
            StringBuilder hexString = new StringBuilder();
            for (byte b : hashBytes) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (NoSuchAlgorithmException | NoSuchProviderException e) {
            throw new RuntimeException(e);
        }
    }
}