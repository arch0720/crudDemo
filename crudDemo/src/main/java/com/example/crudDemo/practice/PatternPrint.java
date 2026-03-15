package com.example.crudDemo.practice;

public class PatternPrint {
    /*12345
    * 6789
    * 123
    * 45
    * 6*/
    public static void main(String[] args) {
        int n=5;
        int num=1;
        while(n>0){
            for(int i=0;i<n;i++){
                System.out.print(num++);

                if(num==10){
                    num=1;
                }
            }
            System.out.println();
            n--;
        }


    }
}


