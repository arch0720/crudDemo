package com.example.crudDemo.stream;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

public class CountFrequency {
    public static void main(String[] args) {
        String s="Archana r";
        AtomicInteger index=new AtomicInteger(0);
        Map<Character,Long> freq=s.toLowerCase().replaceAll("\\s+","").chars()
                .mapToObj(c->(char)c)
                .collect(Collectors.groupingBy(c->c,Collectors.counting()));
        //System.out.println(freq);

        //findSecond Repeating(duplicate) Char In String
      Map<Character, List<Integer> > map=  s.toLowerCase().replaceAll("\\s+"," ").chars()
                .mapToObj(c->(char)c)
                .collect(Collectors.groupingBy(c->c, LinkedHashMap::new,Collectors.mapping(c->index.getAndIncrement(),Collectors.toList())));

      map.entrySet()
                .stream().filter(e->e.getValue().size()>1)
                .skip(1)
                .findFirst()
                .ifPresent(e ->
                      System.out.println(
                              e.getKey() + " index " +
                                      e.getValue().get(0) + ", " +
                                      e.getValue().get(1)
                      )
              );


        //System.out.println(repeating);
    }


}
