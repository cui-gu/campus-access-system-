package com.platform.Dao;

import com.platform.model.Department;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Security;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class DepartmentDao extends BaseDao {
    private BaseDao baseDao = new BaseDao();

    //增加
    public boolean addDepartment(Department department) throws DaoException{
        String sql="insert into departments values(?,?,?)";
        try(Connection conn=getConnection();
            PreparedStatement pstmt =conn.prepareStatement(sql))
        {
            pstmt.setString(1,department.getDept_id());
            pstmt.setString(2,department.getType());
            pstmt.setString(3,department.getDept_name());
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        }catch(SQLException se){
            se.printStackTrace();
            throw new DaoException("添加部门失败");
        }
    }
    //查询所有部门
    public ArrayList<Department> findallDepartment()throws DaoException {
        ArrayList<Department> deptlist = new ArrayList<Department>();
        String sql = "select * from departments";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rst = pstmt.executeQuery()) {
            while (rst.next()) {
                Department department = new Department();
                department.setDept_id(rst.getString("dept_id"));
                department.setType(rst.getString("type"));
                department.setDept_name(rst.getString("dept_name"));
                deptlist.add(department);
            }
            return deptlist;
        } catch (SQLException se) {
            se.printStackTrace();
            return null;
        }
    }
    //修改
    public boolean editDepartment(Department department) throws DaoException{
        String sql = "UPDATE departments SET dept_id = ?, type = ?,dept_name=? WHERE dept_id = ?";
        try(Connection conn=getConnection();
            PreparedStatement pstmt =conn.prepareStatement(sql))
        {
            pstmt.setString(1, department.getDept_id());
            pstmt.setString(2, department.getType());
            pstmt.setString(3, department.getDept_name());
            pstmt.setString(4, department.getDept_id());
            pstmt.executeUpdate();
            return true;
        }catch(SQLException se){
            se.printStackTrace();
            return false;
        }
    }
    //删除
    public boolean delDepartment(String dept_id) throws DaoException{
        String sql = "DELETE FROM departments WHERE dept_id = ?";
        try(Connection conn=getConnection();
            PreparedStatement pstmt =conn.prepareStatement(sql))
        {
            pstmt.setString(1, dept_id);
            // 执行删除操作
            pstmt.executeUpdate();
            return true;
        }catch(SQLException se){
            se.printStackTrace();
            return false;
        }
    }
    //通过ID查找
    public Department findbyid(String id) throws DaoException{
        String sql="select * from departments where dept_id =?";
        try(Connection conn=getConnection();
            PreparedStatement pstmt=conn.prepareStatement(sql)){
            pstmt.setString(1,id);
            try(ResultSet rst=pstmt.executeQuery()){
                if(rst.next()){
                    Department department=new Department();
                    department.setDept_id(rst.getString("dept_id"));
                    department.setType(rst.getString("type"));
                    department.setDept_name(rst.getString("dept_name"));
                    return department;
                }
            }
        }catch(SQLException se){
            throw new DaoException("查找部门失败");
        }
        return null;
    }
    public ArrayList<Department> findByFuzzyName(String name) throws DaoException{
        ArrayList<Department> custlist = new ArrayList<>();
        String sql = "select * from departments where dept_name like ?";

        // 修正：使用 getConnection() 方法获取连接
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, "%" + name + "%");
            try (ResultSet rst = pstmt.executeQuery()) {
                while (rst.next()) {
                    Department department = new Department();
                    department.setDept_id(rst.getString("dept_id"));
                    department.setType(rst.getString("type"));
                    department.setDept_name(rst.getString("dept_name"));
                    custlist.add(department);
                }
            }
        } catch (SQLException se) {
            se.printStackTrace();
        }

        return custlist;
    }
    // 获取所有部门名称
    public ArrayList<String> getAllDepartmentNames() throws DaoException {
        ArrayList<String> departmentNames = new ArrayList<>();
        String sql = "SELECT dept_name FROM departments";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rst = pstmt.executeQuery()) {
            while (rst.next()) {
                departmentNames.add(rst.getString("dept_name"));
            }
            return departmentNames;
        } catch (SQLException se){
            se.printStackTrace();
            return null;
        }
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



