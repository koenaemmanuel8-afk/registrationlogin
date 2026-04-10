/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.registrationlogin;

/**
 *
 * @author Administrator
 */

import java.util.Scanner;
import java.util.regex.Pattern;

public class Registrationlogin {

 

    static String Username;
    static String Password;
    static String Phone;

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("=== REGISTRATION ===");

        // Username
        while (true) {
            
            System.out.print("Enter username (must contain '_' and max 5 chars): ");
            String username = input.nextLine();

            if (isValidUsername(username)) {
                Username = username;
                
                System.out.println("Username successfully captured.");
                break;
            } else {
                
                System.out.println("Invalid username format.");
            }
        }

        // Password
        while (true) {
            System.out.print("Enter password (8+ chars, capital, number, special char): ");
            String password = input.nextLine();

            if (isValidPassword(password)) {
                Password = password;
                System.out.println("Password successfully captured.");
                break;
            } else {
                
                System.out.println("Invalid password format.");
            }
        }

        // Phone Number
        while (true) {
            System.out.print("Enter SA cellphone (+27XXXXXXXXX): ");
            String phone = input.nextLine();

            if (isValidPhone(phone)) {
                Phone = phone;
                System.out.println("Phone number successfully captured.");
                break;
            } else {
                System.out.println("Invalid phone number.");
            }
        }

        System.out.println("\n=== LOGIN ===");

        // Login
        System.out.print("Enter username: ");
        String loginUser = input.nextLine();

        System.out.print("Enter password: ");
        String loginPass = input.nextLine();

        if (authenticate(loginUser, loginPass)) {
            System.out.println("Login successful! Welcome " + loginUser);
        } else {
            System.out.println("Login failed. Incorrect username or password.");
        }

        input.close();
    }

    // USERNAME VALIDATION
    public static boolean isValidUsername(String username) {
        return username.contains("_") && username.length() <= 5;
    }

    // PASSWORD VALIDATION
    public static boolean isValidPassword(String password) {
        return password.matches("^(?=.*[A-Z])(?=.*[0-9])(?=.*[@#$%^&+=!]).{8,}$");
    }

    // PHONE VALIDATION (SA format)
    public static boolean isValidPhone(String phone) {
        return Pattern.matches("^\\+27\\d{9}$", phone);
    }

    // LOGIN AUTHENTICATION
    public static boolean authenticate(String username, String password) {
        return username.equals(Username) && password.equals(Password);
    }
}