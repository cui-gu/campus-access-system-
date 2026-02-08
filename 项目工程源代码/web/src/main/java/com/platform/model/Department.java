package com.platform.model;

public class Department {
    private String dept_id;
    private String type;
    private String dept_name;


    public Department(String dept_id, String type, String dept_name) {
        this.dept_id = dept_id;
        this.type = type;
        this.dept_name = dept_name;
    }
    public Department() {}


    public String getDept_id() {
        return dept_id;
    }
    public void setDept_id(String dept_id) {
        this.dept_id = dept_id;
    }
    public String getType() {
        return type;
    }
    public void setType(String type) {
        this.type = type;
    }
    public String getDept_name() {
        return dept_name;
    }
    public void setDept_name(String dept_name) {
        this.dept_name = dept_name;
    }
}
