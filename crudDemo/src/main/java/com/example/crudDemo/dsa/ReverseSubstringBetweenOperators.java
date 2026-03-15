package com.example.crudDemo.dsa;

public class ReverseSubstringBetweenOperators {
    public static void main(String[] args) {
        String str="abc+efg*ijk-lmn";
        System.out.println(reverseStringBetweenOperators(str));
    }

    private static String reverseStringBetweenOperators(String str) {
        char[] arr = str.toCharArray();
        int start=0;

        for(int i=0;i<=arr.length;i++){
            if(i==arr.length || !Character.isLetter(arr[i])){
                reverseString(arr,start,i-1);
                start=i+1;
            }
        }
        return new  String(arr);
    }

    private static void reverseString(char[] arr, int left, int right) {
        char temp=arr[left];
        arr[left]=arr[right];
        arr[right]=temp;
        left++;
        right--;

    }
}
