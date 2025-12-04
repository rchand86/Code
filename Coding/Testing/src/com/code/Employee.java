package com.code;

public class Employee {
    private String date;
    private String salary;



    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    private String name;

    public int getSalary2() {
        return salary2;
    }

    public void setSalary2(int salary2) {
        this.salary2 = salary2;
    }

    private int salary2;

    public String getDept() {
        return dept;
    }

    public void setDept(String dept) {
        this.dept = dept;
    }

    private String dept;

    public Employee(String date, String salary) {
        this.date = date;
        this.salary = salary;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getSalary() {
        return salary;
    }

    public void setSalary(String salary) {
        this.salary = salary;
    }

    public Employee(String name, String dept, String salary, int salary2) {

        this.name = name;

        this.dept = dept;
        this.salary = salary;
        this.salary2 = salary2;
    }
}
