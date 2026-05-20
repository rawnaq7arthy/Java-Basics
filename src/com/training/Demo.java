package com.training;

import java.util.Scanner;

public class Demo {

    public static void main(String[] args) {

        // Scanner object
        Scanner sc = new Scanner(System.in);

        // Loop until user exits
        int i = 0;
        while (true) {
            System.out.println("Enter X to exit or any other key to continue");
            String choice = sc.nextLine();

            if (choice.equalsIgnoreCase("X")) {
                break;
            }

            i++;

            // Input first name
            System.out.println("Enter first name of customer " + i);
            String firstName = sc.nextLine();

            // Input last name
            System.out.println("Enter last name of customer " + i);
            String lastName = sc.nextLine();

            // Input age
            System.out.println("Enter age of customer " + i);
            int age = sc.nextInt();
            sc.nextLine().charAt(0);

            // Check eligibility
            if (age >= 18) {
                System.out.println(firstName + " " + lastName + " is eligible to open an account");
            } else {
                System.out.println(firstName + " " + lastName + " is not eligible to open an account");
            }
        }

        // Total customers
        System.out.println("Total number of customers saved: " + i);
        for(int j = 0; j<3;j++) {
        	System.out.println("Number of Iteration:"+j+1);
        }
        int k = 0 ;
        do {
        	System.out.println("Inside do while loop");
        	k++;
        }while (k<3);
        // Primitive data types
        byte b = 112;
        short s = 115;

        // Casting
        s = b;
        b = (byte) s;

        // Fixed details
        String fName = "Raunaq";
        String lName = "Al Harthi";
        int customerAge = 25;

        // Output
        System.out.println("Customer Class");
        System.out.println("Customer Name and Age: " + fName + " " + lName + " is " + customerAge + " years old!");
        System.out.println("Byte Value: " + b);
        System.out.println("Short Value: " + s);
    }
}