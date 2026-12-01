package com.java.basics;

import java.util.Stack;

public class StackExample {

    public static void main(String[] args) {

        Stack<String> operations = new Stack<>();

        // Adding 5 operations
        operations.push("Typing");
        operations.push("Copy");
        operations.push("Paste");
        operations.push("Delete");
        operations.push("Undo");

        System.out.println("Text Editor Operations:");
        System.out.println(operations);

        // Display latest operation
        System.out.println("Latest Operation: " + operations.peek());

        // Remove latest operation
        System.out.println("Removed Operation: " + operations.pop());

        // Display updated operations
        System.out.println("After Removing Operation:");
        System.out.println(operations);

        // Display total operations
        System.out.println("Total Operations: " + operations.size());

    }
}