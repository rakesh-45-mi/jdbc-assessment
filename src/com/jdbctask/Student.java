package com.jdbctask;

public class Student {
    private int id;
    private String regNo;
    private String name;
    private String dept;
    private String email;
    public Student() {
    }
    public Student(String regNo, String name, String dept, String email) {
        this.regNo = regNo;
        this.name = name;
        this.dept = dept;
        this.email = email;
    }
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getRegNo() {
        return regNo;
    }

    public void setRegNo(String regNo) {
        this.regNo = regNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDept() {
        return dept;
    }

    public void setDept(String dept) {
        this.dept = dept;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}