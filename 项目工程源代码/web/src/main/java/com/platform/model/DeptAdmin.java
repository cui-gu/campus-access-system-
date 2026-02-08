package com.platform.model;

public class DeptAdmin {
    private String name;    //姓名
    private String nickname;    //登录名
    private String password;    //密码
    private String deptName;    //所在部门
    private String telephone;   //联系电话
    private boolean socialRight = false; // 新增属性，默认值为 false
    private boolean officalRight = false; // 新增属性，默认值为 false
    private String role; // 新增属性

    public DeptAdmin(String name, String nickname, String password, String deptName, String telephone, String role) {
        this.name = name;
        this.nickname = nickname;
        this.password = password;
        this.deptName = deptName;
        this.telephone = telephone;
        this.role = role;
    }
    public DeptAdmin() {}

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getNickname() {
        return nickname;
    }
    public void setNickname(String nickname) {
        this.nickname = nickname;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public String getDeptName() {
        return deptName;
    }
    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }
    public String getTelephone() {
        return telephone;
    }
    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }
    public boolean isSocialRight() {
        return socialRight;
    }
    public void setSocialRight(boolean socialRight) {
        this.socialRight = socialRight;
    }
    public boolean isOfficalRight() {
        return officalRight;
    }
    public void setOfficalRight(boolean officalRight) {
        this.officalRight = officalRight;
    }
    public String getRole() {
        return role;
    }
    public void setRole(String role) {
        this.role = role;
    }
}