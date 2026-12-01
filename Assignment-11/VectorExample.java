package com.java.basics;

import java.util.Vector;

public class VectorExample {

    public static void main(String[] args) {

        Vector<String> students = new Vector<>();

        // Adding 5 student records
        students.add("Arun");
        students.add("Divya");
        students.add("Priya");
        students.add("Rahul");
        students.add("Hema");

        System.out.println("Student Records:");

        for (String name : students) {
            System.out.println(name);
        }

        // Adding student using Thread 1
        Thread t1 = new Thread(() -> {
            students.add("Kumar");
            System.out.println("Thread 1 added Kumar");
        });

        // Adding student using Thread 2
        Thread t2 = new Thread(() -> {
            students.add("Anu");
            System.out.println("Thread 2 added Anu");
        });

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("Updated Student Records:");

        synchronized (students) {
            for (String name : students) {
                System.out.println(name);
            }
        }
    }
}