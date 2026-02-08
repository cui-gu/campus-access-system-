package com.platform.Dao;

import com.platform.model.DeptAdmin;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Security;
import java.sql.*;
import java.util.ArrayList;

public class DeptAdminDao extends BaseDao {

    //增加
    public boolean addDeptAdmin(DeptAdmin deptAdmin) throws DaoException{
        String sql="insert into admins values(?,?,?,?,?,?,?,?)";
        try(Connection conn=getConnection();
            PreparedStatement pstmt =conn.prepareStatement(sql))
        {
            pstmt.setString(1,deptAdmin.getName());
            pstmt.setString(2,deptAdmin.getNickname());
            String Sm3Password=sm3(deptAdmin.getPassword());
            pstmt.setString(3,Sm3Password);
            pstmt.setString(4,deptAdmin.getDeptName());
            pstmt.setString(5,deptAdmin.getTelephone());
            pstmt.setBoolean(6, false);
            pstmt.setBoolean(7, false);
            pstmt.setString(8, "dept_admin"); // 新增
            pstmt.executeUpdate();
            return true;
        }catch(SQLException se){
            se.printStackTrace();
            return false;
        }
    }
    //查询所有部门管理员
    public ArrayList<DeptAdmin> findallDeptAdmin()throws DaoException {
        ArrayList<DeptAdmin> DeptAdminlist = new ArrayList<DeptAdmin>();
        String sql = "select * from admins WHERE role = 'dept_admin'";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rst = pstmt.executeQuery()) {
            while (rst.next()) {
                DeptAdmin deptAdmin = new DeptAdmin();
                deptAdmin.setName(rst.getString("name"));
                deptAdmin.setNickname(rst.getString("Nickname"));
                deptAdmin.setDeptName(rst.getString("DeptName"));
                deptAdmin.setTelephone(rst.getString("Telephone"));
                deptAdmin.setSocialRight(rst.getBoolean("socialRight"));
                deptAdmin.setOfficalRight(rst.getBoolean("officalRight"));
                deptAdmin.setRole(rst.getString("role"));
                DeptAdminlist.add(deptAdmin);
            }
            return DeptAdminlist;
        } catch (SQLException se) {
            se.printStackTrace();
            return null;
        }
    }
    //修改
    public boolean editDeptAdmin(DeptAdmin deptAdmin) throws DaoException{
        String sql = "UPDATE admins SET name = ?, nickname = ?,deptName=?,telephone=? WHERE nickname = ?";
        try(Connection conn=getConnection();
            PreparedStatement pstmt =conn.prepareStatement(sql))
        {
            pstmt.setString(1, deptAdmin.getName());
            pstmt.setString(2, deptAdmin.getNickname());
            pstmt.setString(3, deptAdmin.getDeptName());
            pstmt.setString(4, deptAdmin.getTelephone());
            pstmt.setString(5, deptAdmin.getNickname());
            pstmt.executeUpdate();
            return true;
        }catch(SQLException se){
            se.printStackTrace();
            return false;
        }
    }
    //修改社会公众(socialRight)预约管理权限
    public boolean editDeptAdminSocialRight(String nickname,boolean right) throws DaoException{
        String sql = "UPDATE admins SET socialRight=? WHERE nickname = ?";
        try(Connection conn=getConnection();
            PreparedStatement pstmt =conn.prepareStatement(sql))
        {
            pstmt.setBoolean(1, right);
            pstmt.setString(2, nickname);
            pstmt.executeUpdate();
            return true;
        }catch(SQLException se){
            se.printStackTrace();
            return false;
        }
    }
    //修改社会公众(socialRight)预约管理权限
    public boolean editDeptAdminOfficialRight(String nickname,boolean right) throws DaoException{
        String sql = "UPDATE admins SET officalRight=? WHERE nickname = ?";
        try(Connection conn=getConnection();
            PreparedStatement pstmt =conn.prepareStatement(sql))
        {
            pstmt.setBoolean(1, right);
            pstmt.setString(2, nickname);
            pstmt.executeUpdate();
            return true;
        }catch(SQLException se){
            se.printStackTrace();
            return false;
        }
    }
    //删除
    public boolean delDeptAdmin(String nickname) throws DaoException{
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
    public DeptAdmin findbyNickname(String nickname) throws DaoException{
        String sql="select * from admins where nickname =? AND role = 'dept_admin'";
        try(Connection conn=getConnection();
            PreparedStatement pstmt=conn.prepareStatement(sql)){
            pstmt.setString(1,nickname);
            try(ResultSet rst=pstmt.executeQuery()){
                if(rst.next()){
                    // 仅在找到记录时创建对象并设置属性
                    DeptAdmin deptAdmin=new DeptAdmin();
                    deptAdmin.setName(rst.getString("name"));
                    deptAdmin.setNickname(rst.getString("nickname"));
                    deptAdmin.setDeptName(rst.getString("deptName"));
                    deptAdmin.setTelephone(rst.getString("telephone"));
                    deptAdmin.setSocialRight(rst.getBoolean("socialRight"));
                    deptAdmin.setOfficalRight(rst.getBoolean("officalRight"));
                    return deptAdmin;
                }
                // 未找到记录，返回null
                return null;
            }
        }catch(SQLException se){
            // 将SQLException包装为DaoException抛出，而不是返回null
            throw new DaoException("查找部门管理员失败");
        }
    }
    //模糊查找
    // 在DeptAdminDao类中修改或添加这个方法
    public ArrayList<DeptAdmin> findByFuzzyName(String keyword) throws DaoException {
        ArrayList<DeptAdmin> result = new ArrayList<>();
        String sql = "SELECT * FROM admins WHERE (name LIKE ? OR nickname LIKE ?) AND role = 'dept_admin'";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // 设置模糊查询参数，例如搜索"张"会匹配所有包含"张"的记录
            pstmt.setString(1, "%" + keyword + "%");
            pstmt.setString(2, "%" + keyword + "%");

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    DeptAdmin admin = new DeptAdmin();
                    admin.setName(rs.getString("name"));
                    admin.setNickname(rs.getString("nickname"));
                    admin.setPassword("***");
                    admin.setDeptName(rs.getString("deptName"));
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