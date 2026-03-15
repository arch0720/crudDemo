package com.example.crudDemo;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Test {
    public static void main(String[] args) {
        String s="Archana r";
        AtomicInteger atomicInteger=new AtomicInteger(0);


    Map<Character,List<Integer>> secondDuplicateChar= s.toLowerCase().chars()
                .mapToObj(c->(char)c)
                .filter(c -> c != ' ')
                .collect(Collectors.groupingBy(c->c,LinkedHashMap::new,Collectors.mapping(c->atomicInteger.getAndIncrement(),Collectors.toList())));

        secondDuplicateChar.entrySet()
                .stream().filter(e->e.getValue().size()>1)
                .skip(1)
                .forEach(e-> System.out.println("Second duplicate char in String with index is:  "+ e.getKey()+"->"+e.getValue()));


    }



    }


