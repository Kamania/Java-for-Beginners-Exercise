package com.amigoscode.comparison_operator;

public class Exercise {
    public static void main(String[] args) {
        /*
            Write a program that compares two numbers. Use any comparison operator
            Create 3 variables.
            2 variables to store both numbers and 1 variable store the result
            Print the result
        */
        int firstValue = 25;
        int secondValue = 30;
        String result;

        if (firstValue > secondValue){
            result = firstValue + " is greater than " + secondValue;
        }else if (secondValue > firstValue){
            result = secondValue + " is greater than " + firstValue;
        }else {
            result = firstValue + " is equal to " + secondValue;
        }

        System.out.println(result);
    }
}