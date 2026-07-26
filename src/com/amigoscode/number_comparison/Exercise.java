package com.amigoscode.number_comparison;

public class Exercise {
    public static void main(String[] args) {
        /*
            Write a program that compares two numbers. i.e x > y
            Create 3 variables.
            2 to store both numbers and 1 to store the result
            Print the result
        */

        int val1 = 34;
        int val2 = 90;

        String result;

        if (val1 > val2) {
            result = val1 + " is greater than " + val2;
        } else if (val2 > val1){
            result = val2 + " is greater than " + val1;
        } else {
            result = val1 + " is equal to " + val2;
        }

        System.out.println(result);
    }
}