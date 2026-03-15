package com.example.crudDemo.stream;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;


public class FindNumbersCharacters {
    public static void main(String[] args) {
        Stream<String> stringStream=Stream.of("Hello","How","are","you");
        Stream<String> filteredStream=stringStream.filter((String name)->name.length()<=3);
        List<String> filteredString=filteredStream.toList();
        System.out.println(filteredString);
    }
}

 class SecondDuplicateChar {
    public static void main(String[] args) {
        String string = "archana r";
        String s=string.replaceAll("\\s+","");

        Map<Character, List<Integer>> map = new LinkedHashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            //if (ch !=' ') { // ignoring space
                map.computeIfAbsent(ch, k -> new ArrayList<>()).add(i);
           // }
        }

        int duplicateCount = 0;

        for (Map.Entry<Character, List<Integer>> entry : map.entrySet()) {
            if (entry.getValue().size() > 1) {
                duplicateCount++;
                if (duplicateCount == 2) {
                    System.out.println(
                            entry.getKey() + " index " +
                                    entry.getValue().get(0) + ", " +
                                    entry.getValue().get(1)
                    );
                    break;
                }
            }
        }
    }
}
