package com.example.crudDemo.collection;


import org.apache.logging.log4j.util.PropertySource;

import java.util.*;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class CollectionQuestionsExample {

    public static void main(String[] args) {
        Employees emp=new Employees(1,"Archana",32,200000.00);
        Employees emp1=new Employees(2,"Aru",25,20000.00);
        Employees emp2=new Employees(3,"Anku",28,300000.00);
        Employees emp3=new Employees(4,"Akku",23,2000.0);

        List<Employees> employeesList=new ArrayList<>();
        employeesList.add(emp);
        employeesList.add(emp1);
        employeesList.add(emp2);
        employeesList.add(emp3);

//        Optional<Employees> secondHighestSalary=employeesList.stream()
//                .sorted((e1, e2) -> Double.compare(e2.getSalary(), e1.getSalary()))
//                .findFirst();

        Optional<Double> highestSalary=
                employeesList.stream()
                                .map(Employees::getSalary)
                                        .distinct()
                                                .sorted((a,b)->Double.compare(b,a))
                                                      .skip(1)
                                                        .findFirst();




    //    highestSalary.ifPresent(salary->System.out.println("Employee with second Highest salary is:"+salary));

    }


}
