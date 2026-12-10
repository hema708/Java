package com.java.basics;

import java.util.TreeMap;

public class TreeMapExample {

    public static void main(String[] args) {

        TreeMap<Integer, String> students = new TreeMap<>();

        students.put(103, "Arun");
        students.put(101, "Priya");
        students.put(104, "Hema");
        students.put(102, "Rahul");

        System.out.println(students);
    }
}