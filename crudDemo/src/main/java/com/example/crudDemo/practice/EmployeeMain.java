package com.example.crudDemo.practice;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class EmployeeMain {
    public static void main(String[] args) {
        List<Employee> employeeList=List.of(
                new Employee("Archana","abc@gmail",new Address(1,"Gurgaon","Haryana","122022")),
                new Employee("Ankit","abc@gmail",new Address(1,"Gurgaon","Haryana","122022")),
                new Employee("Akanksha","abc@gmail",new Address(1,"Noida","Haryana","201301"))
        );

        Map<String,List<String>> employeePin=employeeList
                .stream()
                .collect(Collectors
                        .groupingBy(employee -> employee.getAddress().getPinCode()
                                ,Collectors.mapping(Employee::getName,Collectors.toList())));

       // System.out.println(employeePin);

        employeePin.forEach((pincode,name)-> System.out.println(pincode+" -> "+name));
    }
}
