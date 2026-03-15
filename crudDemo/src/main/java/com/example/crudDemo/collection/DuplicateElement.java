package com.example.crudDemo.collection;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class DuplicateElement {
    public static void main(String[] args) {
        List<Integer> numbers=List.of(1,2,3,4,2,6,4,5,1,9);
        Map<Integer,Long> duplicates=numbers.stream()
                .collect(Collectors.groupingBy(n->n,Collectors.counting()));

        System.out.println(duplicates);

    }
}
