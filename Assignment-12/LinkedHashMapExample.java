package com.java.basics;

import java.util.LinkedHashMap;

public class LinkedHashMapExample {

    public static void main(String[] args) {

        LinkedHashMap<Integer, String> orders = new LinkedHashMap<>();

        orders.put(101, "Laptop");
        orders.put(102, "Mobile");
        orders.put(103, "Headphones");

        orders.put(101, "Keyboard");

        System.out.println(orders);

    }
}