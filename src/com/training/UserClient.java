package com.training;

import java.util.Scanner;

public class UserClient {

    public static void main(String[] args) {
    	Admin admin = new Admin("Adm101","Anwar","bct@mail.com",true);
		System.out.println(admin);      // Static object creation
		
		
		
        User user1 = new User("A100", "Raunaq", "Raunaq@gmail.com");
        User user2 = new User("A200", "Iman", "iman@gmail.com");

        // Static variable (class-level)
        User.organizationName = "OAB";

        // Output user1
        System.out.println(
            "User ID: " + user1.getUserId() +
            " User Name: " + user1.getUserName() +
            " User Email: " + user1.getUserEmail() +
            " Organization Name: " + User.organizationName
        );

        // Output user2
        System.out.println(
            "User ID: " + user2.getUserId() +
            " User Name: " + user2.getUserName() +
            " User Email: " + user2.getUserEmail() +
            " Organization Name: " + User.organizationName
        );

        // Single user input (user3)
        Scanner su = new Scanner(System.in);

        System.out.println("\nEnter details for User 3");

        System.out.print("Enter User ID: ");
        String userId = su.nextLine();

        System.out.print("Enter User Name: ");
        String userName = su.nextLine();

        System.out.print("Enter User Email: ");
        String userEmail = su.nextLine();

        User user3 = new User(userId, userName, userEmail);

        // Output user3
        System.out.println("\n--- User 3 Details ---");

        System.out.println(
            "User ID: " + user3.getUserId() +
            " User Name: " + user3.getUserName() +
            " User Email: " + user3.getUserEmail()
        );

        // Ask how many users
        System.out.print("\nHow many users do you want to create? ");
        int count = su.nextInt();
        su.nextLine(); // clear buffer

        User[] users = new User[count];

        // Take input and create objects
        for (int i = 0; i < count; i++) {

            System.out.println("\nEnter details for User " + (i + 1));

            System.out.print("Enter User ID: ");
            String id = su.nextLine();

            System.out.print("Enter User Name: ");
            String name = su.nextLine();

            System.out.print("Enter User Email: ");
            String email = su.nextLine();

            users[i] = new User(id, name, email);
        }

        // Display 3rd user using array
        if (count >= 3) {
            System.out.println("\n--- 3rd User Details ---");
            System.out.println(
                "User ID: " + users[2].getUserId() +
                " User Name: " + users[2].getUserName() +
                " User Email: " + users[2].getUserEmail()
            );
        } else {
            System.out.println("\nLess than 3 users created.");
        }

        // Output all users
        System.out.println("\n--- All Users Details ---");

        for (int i = 0; i < count; i++) {
            System.out.println(
                "User ID: " + users[i].getUserId() +
                " User Name: " + users[i].getUserName() +
                " User Email: " + users[i].getUserEmail()
            );
        }
    }
}