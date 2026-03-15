package com.example.crudDemo.dsa;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class SortingStream {
    public static void main(String[] args) {
        List<Employee> employees=List.of(
                new Employee(1,"Archana","32","IT",10000.0),
                new Employee(1,"Archi","30","ML",15000.0),
                new Employee(1,"Archita","28","IT",18000.0)

        );
        //sort the employee by salary

        Employee  highestSalaryEmp= employees.stream()
                .sorted(Comparator.comparing(Employee::getSalary).reversed())
                        .skip(2)
                                .findFirst()
                                        .orElse(null);

        System.out.println(highestSalaryEmp.getSalary());


    }
}

class Employee{
    private int id;
    private String name;
    private String age;
    private String department;

    private double salary;

    public Employee(int id, String name, String age, String department, double salary) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.department = department;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getAge() {
        return age;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }
}
