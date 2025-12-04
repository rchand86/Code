package com.code;

public class Employee1 {

    public Employee1(String name, String dept, double grade) {
        this.name = name;
        this.dept = dept;
        this.grade = grade;
    }

    private String name;
    private String dept;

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

    public double getGrade() {
        return grade;
    }

    public void setGrade(double grade) {
        this.grade = grade;
    }

    private double grade;
}
