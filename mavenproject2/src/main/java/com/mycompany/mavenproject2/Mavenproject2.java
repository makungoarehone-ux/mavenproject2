
package com.mycompany.mavenproject2;

import java.util.Scanner;

public class Mavenproject2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        
        //Create your Account
        System.out.print("Enter your firstname: ");
        String firstname = sc.nextLine();

        System.out.print("Enter your lastname: ");
        String lastname = sc.nextLine();
        
        System.out.println("Enter phone number:");
        String phoneNumber = sc.nextLine();
       
        //Loging in into the Account
        
        System.out.println("Enter username:");
        String username = sc.nextLine();

        System.out.println("Enter password:");
        String password = sc.nextLine();

        // Create Login System
        Login login = new Login(username, password,phoneNumber);

        String registrationStatus = login.registerUser();
        System.out.println(registrationStatus);

        if (registrationStatus.equals("Username and password registered successfully")) {

            System.out.println("Enter username for login:");
            String enteredUsername = sc.nextLine();

            System.out.println("Enter password for login:");
            String enteredPassword = sc.nextLine();

            boolean loginSuccessful = login.loginUser(
                    enteredUsername, enteredPassword, firstname, lastname
            );

            System.out.println(login.returnLoginStatus(loginSuccessful));
        }

        sc.close();
    }
}

// Separate Login class
class Login {

    private String username;
    private String password;
    private String phoneNumber;

    public Login(String username, String password, String phoneNumber) {
        this.username = username;
        this.password = password;
        this.phoneNumber = phoneNumber;
    }

    public boolean checkUserName() {
        if (username.length() > 5 || !username.contains("_")) {
            System.out.println("Username is not correctly formatted, please ensure that your username contains an underscore and is no more than 5 characters in length.");
            return false;
        }
        System.out.println("Username successfully captured");
        return true;
    }

    public boolean checkPasswordComplexity() {
        if (password.length() < 8 ||
            !password.matches(".*[A-Z].*") ||
            !password.matches(".*\\d.*") ||
            !password.matches(".*[^a-zA-Z0-9].*")) {

            System.out.println("Password is not correctly formatted, please ensure that the password contains at least 8 characters, a capital letter, a number and a special character.");
            return false;
        }

        System.out.println("Password successfully captured");
        return true;
    }

    public boolean checkPhoneNumber() {
        if (phoneNumber.startsWith("+27")) {
            String rest = phoneNumber.substring(3);
            if (rest.matches("\\d{9}")) {
                System.out.println("Phone number successfully captured");
                return true;
            }
        } 
        else if (phoneNumber.startsWith("0")) {
            if (phoneNumber.matches("0\\d{9}")) {
                System.out.println("Phone number successfully captured");
                return true;
            }
        }

        System.out.println("Phone number is not correctly formatted. It must start with +27 or 0 and be valid.");
        return false;
    }

    public String registerUser() {
        if (!checkUserName() || !checkPasswordComplexity() || !checkPhoneNumber()) {
            return "Registration unsuccessful";
        } else {
            return "Username and password registered successfully";
        }
    }

    public boolean loginUser(String enteredUsername, String enteredPassword,
                             String firstname, String lastname) {

        if (enteredUsername.equals(username) && enteredPassword.equals(password)) {
            System.out.println("Welcome, " + firstname + " " + lastname + ", it is great to see you again.");
            return true;
        } else {
            System.out.println("Username or password is  incorrect, please try again.");
            return false;
        }
    }

    public String returnLoginStatus(boolean isSuccessful) {
        if (isSuccessful) {
            return "Login successful";
        } else {
            return "Login unsuccessful. Username or password is incorrect";
        }
    }
}