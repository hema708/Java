package com.java.basics;

import java.util.LinkedList;

public class LinkedListExample {

    public static void main(String[] args) {

        LinkedList<String> songs = new LinkedList<>();

        // Adding 5 songs
        songs.add("Melody Song");
        songs.add("Love Song");
        songs.add("Friendship Song");
        songs.add("Happy Song");
        songs.add("Travel Song");

        System.out.println("Music Playlist:");
        System.out.println(songs);

        // Add song at beginning
        songs.addFirst("New Song");

        System.out.println("After Adding First Song:");
        System.out.println(songs);

        // Remove song from end
        songs.removeLast();

        System.out.println("After Removing Last Song:");
        System.out.println(songs);

        // Display first song
        System.out.println("First Song: " + songs.getFirst());

        // Display last song
        System.out.println("Last Song: " + songs.getLast());
    }
}