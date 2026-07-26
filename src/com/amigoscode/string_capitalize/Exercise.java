package com.amigoscode.string_capitalize;

public class Exercise {
    public static void main(String[] args) {
        // Write a program that transform "amigoscode" to "Amigoscode"
        String text = "amigoscode";
        char firstChar = Character.toUpperCase(text.charAt(0));
        String remaining = text.substring(1, text.length());

        System.out.println(firstChar + remaining);

    }
}