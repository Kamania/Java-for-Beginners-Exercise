package com.amigoscode.string_equals;

public class Exercise {
    public static void main(String[] args) {
        /*
            Write a program that compares two String contents.
            Create 3 variables.
            2 to store both strings and 1 to store the result
            Print the result
        */

        String text1 = "Java";
        String text2 = "Javascript";

        String results;

        if (text1.equals(text2)){
            results = "'" + text1 + "' equals '" + text2 + "'";
        }else {
            results = "'" + text1 + "' does not equal to '" + text2 + "'";
        }

        System.out.println(results);
    }
}