package com.yurii.pavlenko;

/**
 * Demonstrates precision formatting for financial values using String.format.
 */
public class Solution {
    public static void main(String[] args) {
        // Declare a double variable for the product price
        double productPrice = 123.456;

        // Format the string to show exactly two decimal places
        // %.2f rounds the number and ensures two digits after the point
        String formattedPrice = String.format("Price: %.2f EUR.", productPrice);

        // Print the result to the console
        System.out.println(formattedPrice);
    }
}