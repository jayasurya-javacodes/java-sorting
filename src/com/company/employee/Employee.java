package com.company.employee;

public class Employee implements Comparable<Employee> {

    private int empId;
    private String name;
    private double salary;
    private int experience;

    public int getEmpId() {
        return empId;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    public int getExperience() {
        return experience;
    }

    public Employee(int empId, String name, double salary, int experience) {
        this.empId = empId;
        this.name = name;
        this.salary = salary;
        this.experience = experience;
    }

    @Override
    public int compareTo(Employee e) {
        return Integer.compare(this.experience, e.experience);
    }

    public void displayEmp() {
        System.out.println( empId +" "+ name+" " +  experience+"yrs "+ salary );

    }
}
