// Java program to  find numbers divided by 3 without rest

package com.numbers;

import java.util.Random;

// Main class
public class Main {

    // Main method to run java program
    public static void main(String[] args) {

        // Creating integer variable
        int number = new Random().nextInt();

        // Printing answer to console out
        if (number % 3 == 0) {

            System.out.println(number + " can be divided by 3.");

        } else {

            System.out.println(number + " cannot be divided by 3.");

        }
    }
}