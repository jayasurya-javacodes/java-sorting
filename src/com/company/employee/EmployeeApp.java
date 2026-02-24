package com.company.employee;

import java.util.ArrayList;
import java.util.Collections;

public class EmployeeApp {

    public static void main(String[] args) {

        ArrayList<Employee> list = new ArrayList<>();

        list.add(new Employee(101, "Rahul", 70000, 5));
        list.add(new Employee(102, "Surya", 80000, 6));
        list.add(new Employee(103, "Ankit", 90000, 7));
        list.add(new Employee(104, "Guna", 85000, 9));
        list.add(new Employee(105, "Sai", 95000, 10));

        Collections.sort(list);
        System.out.println("Sorted by Experience (Natural Order) ");
        displayAll(list);

        Collections.sort(list, new EmployeeNameComparator());
        System.out.println("---- Sorted by Name ---- ");
        displayAll(list);

        Collections.sort(list, new EmployeeSalaryComparator());
        System.out.println("----Sorted by Salary (DESC)-----");
        displayAll(list);


    }

    public static void displayAll(ArrayList<Employee> list) {
        for (Employee e : list) {
            e.displayEmp();
        }
    }


}

