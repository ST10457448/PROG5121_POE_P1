
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Student
 */
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Login loginSystem = new Login();

        System.out.println("--- REGISTRATION ---");
        System.out.print("Enter First Name: ");
        String fName = sc.nextLine();
        
        System.out.print("Enter Last Name: ");
        String lName = sc.nextLine();

        System.out.print("Enter Username (must have '_' and be max 5 chars): ");
        String user = sc.nextLine();

        System.out.print("Enter Password (min 8 chars, Capital, Number, Special Char): ");
        String pass = sc.nextLine();

        // Use the registerUser logic we built
        String registrationStatus = loginSystem.registerUser(user, pass, fName, lName);
        System.out.println(registrationStatus);

        // Only proceed to Login if registration worked!
        if (registrationStatus.equals("The two registration conditions have been met")) {
            System.out.println("\n--- LOGIN ---");
            System.out.print("Username: ");
            String loginUser = sc.nextLine();
            
            System.out.print("Password: ");
            String loginPass = sc.nextLine();

            boolean success = loginSystem.loginUser(loginUser, loginPass);
            System.out.println(loginSystem.returnLoginStatus(success));
        }
    }
} 
    

