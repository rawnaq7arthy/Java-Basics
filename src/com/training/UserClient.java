package com.training;

public class UserClient {

	public static void main(String[] args) {
		// String name = "Raunaq";
		User user1 = new User(); //instance variable
		user1.setUserId("A100 ");
		user1.setUserName("Raunaq ");
		user1.setUserEmail("Raunaq@gmail.com");
		System.out.println("User ID: "+user1.getUserId() + 
							"User Name: "+user1.getUserName() + 
							"User Email: " + user1.getUserEmail());
	}

}
