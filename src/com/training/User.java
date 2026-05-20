package com.training;

public class User {

    // Attributes
	//instance variable
	// we convert it to protected to do the inheritance
    protected String userId;
    protected String userName;
    protected String userEmail;

    public User() {
    	System.out.println("User Constructor Called");
    	}
    
    //Constructors
    public User( String userId, String userName, String userEmail) {
    	this.userId = userId;
    	this.userName = userName;
    	this.userEmail = userEmail;
    	}
    
    // Getter for userId
    // static variables
    static String organizationName;
    public String getUserId() {
        return userId;
    }

    // Setter for userId
    public void setUserId(String userId) {
        this.userId = userId;
    }

    // Getter for userName
    public String getUserName() {
        return userName;
    }

    // Setter for userName
    public void setUserName(String userName) {
        this.userName = userName;
    }

    // Getter for userEmail
    public String getUserEmail() {
        return userEmail;
    }

    // Setter for userEmail
    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }
}