package com.example.crudDemo.practice;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class DuplicateName {
    public static void main(String[] args) {

        List<String> names=List.of("Archana","Ankit","Archana");

        names.stream()
                .collect(Collectors.groupingBy(name->name,Collectors.counting()))
                .entrySet().stream()
                .filter(e->e.getValue()>1)
                .map(Map.Entry::getKey)
                .forEach(System.out::println);

    }


}
