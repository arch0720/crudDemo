package com.example.crudDemo.practice;

import java.util.concurrent.atomic.AtomicInteger;

public class BasicClass {
    public static void main(String[] args) {
        AtomicInteger atomicInteger=new AtomicInteger();
        atomicInteger.getAndIncrement();
    }
}
