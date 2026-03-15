package com.example.crudDemo.dsa;

public class FindFirstChar {
    public static String findFirstNonRepeatingChar(String s){
        int[] count=new int[26];
        if(s.isEmpty()||s==null) {
            return "-1";
        }
        for(char c:s.toCharArray()){
            count[c-'a']++;
        }
        for(char c:s.toCharArray()){
            if(count[c-'a']==1){
                return String.valueOf(c);
            }
        }
        return "-1";
    }
    public static void main(String[] args) {
        System.out.println(FindFirstChar.findFirstNonRepeatingChar("swiss"));

    }

}
/////



