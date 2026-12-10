package com.java.basics;

import java.util.HashMap;

public class HashMapExample {

    public static void main(String[] args) {

        HashMap<Integer, String> employee = new HashMap<>();

        employee.put(101, "Arun");
        employee.put(102, "Priya");
        employee.put(103, "Rahul");

        employee.put(101, "Hema");

        System.out.println(employee);

    }
}