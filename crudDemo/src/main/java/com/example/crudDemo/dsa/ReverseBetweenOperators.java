package com.example.crudDemo.dsa;

public class ReverseBetweenOperators {

    public static void main(String[] args) {
        String input = "abc*def-ghi";
        System.out.println(reverseBetweenOperators(input));
    }

    public static String reverseBetweenOperators(String str) {
        char[] arr = str.toCharArray();
        int start = 0;

        for (int i = 0; i <= arr.length; i++) {

            // operator or end of string
            if (i == arr.length || !Character.isLetter(arr[i])) {
                reverse(arr, start, i - 1);
                start = i + 1;
            }
        }
        return new String(arr);
    }

    private static void reverse(char[] arr, int left, int right) {
        while (left < right) {
            char temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }
}

