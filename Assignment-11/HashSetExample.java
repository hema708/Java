package com.java.basics;

import java.util.HashSet;

public class HashSetExample {

    public static void main(String[] args) {

        HashSet<String> emails = new HashSet<>();

        // Adding 5 email addresses
        emails.add("arun@gmail.com");
        emails.add("divya@gmail.com");
        emails.add("priya@gmail.com");
        emails.add("rahul@gmail.com");
        emails.add("hema@gmail.com");

        System.out.println("Registered Email Addresses:");

        for (String email : emails) {
            System.out.println(email);
        }

        // Adding duplicate email
        emails.add("arun@gmail.com");

        System.out.println("After Adding Duplicate Email:");

        for (String email : emails) {
            System.out.println(email);
        }

        System.out.println("Total Emails: " + emails.size());

    }
}