package com.training;

import java.util.Scanner;

public class Customer {

	public static void main(String[] args) {

		// ================================
		// SCANNER OBJECT (CUSTOMER NAME)
		// ================================
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Customer Name:");
		String customerName = sc.nextLine();

		// next() -> single word input
		// nextInt() -> integer input

		// ================================
		// PRIMITIVE DATA TYPES EXAMPLE
		// ================================
		byte b = 112;
		short s = 115;

		// Implicit casting (byte -> short)
		s = b;

		// Explicit casting (short -> byte)
		b = (byte) s;

		// b = s; // Not possible (short > byte)

		// ================================
		// FIXED CUSTOMER DETAILS
		// ================================
		String fName = "Raunaq ";
		String lName = "Al Harthi ";
		int age = 25;

		// ================================
		// SECOND SCANNER (USER INPUT)
		// ================================
		Scanner rr = new Scanner(System.in);

		System.out.print("Enter first name: ");
		String firstName = rr.nextLine();

		System.out.print("Enter last name: ");
		String lastName = rr.nextLine();

		System.out.print("Enter age: ");
		int customerAge = rr.nextInt();

		// ================================
		// ELIGIBILITY CHECK
		// ================================
		if (customerAge >= 18) {
			System.out.println("Eligible to open an account");
		} else {
			System.out.println("Not eligible to open an account");
		}

		// ================================
		// OUTPUT SECTION
		// ================================
		System.out.println("Customer Class");

		System.out.println("Customer Name: " + customerName);

		System.out.println("Customer Name and Age: "
				+ fName + lName + "is "
				+ age + " years old!");

		System.out.println("Customer Name and Age: "
				+ fName + " " + lName
				+ " is " + age + " years old!");

		// ================================
		// BYTE & SHORT OUTPUT
		// ================================
		System.out.println("Byte Value: " + b);
		System.out.println("Short Value: " + s);

		// ================================
		// NOTE
		// ================================
		// Take customer details using Scanner
		// If age >= 18 → eligible
		// else → not eligible
	}

}