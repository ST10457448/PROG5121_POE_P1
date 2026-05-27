
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ST10457448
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

        System.out.print("Enter Username: ");
        String user = sc.nextLine();

        System.out.print("Enter Password: ");
        String pass = sc.nextLine();

        String registrationStatus = loginSystem.registerUser(user, pass, fName, lName);
        System.out.println(registrationStatus);

        // If registration is successful, proceed to login flow
        if (registrationStatus.equals("The two registration conditions have been met")) {
            System.out.println("\n--- LOGIN ---");
            System.out.print("Username: ");
            String loginUser = sc.nextLine();
            
            System.out.print("Password: ");
            String loginPass = sc.nextLine();

            boolean success = loginSystem.loginUser(loginUser, loginPass);
            System.out.println(loginSystem.returnLoginStatus(success));
            
            // ==========================================
            // START OF PART 2: QUICKCHAT APPLICATION
            // ==========================================
            if (success) {
                System.out.println("\nWelcome to QuickChat."); // Required welcome message
                
                System.out.print("How many messages do you wish to enter when the application starts? "); //
                int maxMessages = sc.nextInt();
                sc.nextLine(); // Clear scanner buffer
                
                // Track total number of messages processed across the app
                int totalMessagesSent = 0;
                int messageCounter = 0; // Running auto-increment counter
                
                int choice = 0;
                // Loop continues to run until the user hits Option 3 (Quit)
                while (choice != 3) {
                    System.out.println("\nPlease choose one of the following features from a numeric menu:");
                    System.out.println("1) Send Messages");
                    System.out.println("2) Show recently sent messages");
                    System.out.println("3) Quit");
                    System.out.print("Enter option: ");
                    choice = sc.nextInt();
                    sc.nextLine(); // Clear scanner buffer
                    
                    if (choice == 1) {
                        // Check if we reached the limit defined by the user at startup
                        if (messageCounter >= maxMessages) {
                            System.out.println("You have reached the maximum limit of messages allowed for this session.");
                            continue;
                        }
                        
                        // Capture unique message ID string input
                        System.out.print("Enter a unique Message ID for tracking: ");
                        String msgID = sc.nextLine();
                        
                        System.out.print("Enter Recipient Cell Number: ");
                        String cell = sc.nextLine();
                        
                        System.out.print("Enter Message Content: ");
                        String content = sc.nextLine();
                        
                        // Temporarily instantiate object to validate input entries
                        Message tempMsg = new Message(msgID, messageCounter, cell, content);
                        
                        // Validate inputs using the class logic methods we created
                        if (!tempMsg.checkMessageID()) {
                            System.out.println("Message ID must not be more than 10 characters.");
                            continue;
                        }
                        
                        String cellCheck = tempMsg.checkRecipientCell();
                        System.out.println(cellCheck);
                        if (!cellCheck.equals("Cell phone number successfully captured.")) {
                            continue; // Restart menu loop if validation fails
                        }
                        
                        String lengthCheck = tempMsg.validateMessageLength();
                        System.out.println(lengthCheck);
                        if (!lengthCheck.equals("Message ready to send.")) {
                            continue; // Restart menu loop if too long
                        }
                        
                        // Prompt user options: Send, Disregard, or Store later
                        System.out.println("\nChoose an option for your message:");
                        System.out.println(" - Press 1 to Send Message");
                        System.out.println(" - Press 0 to delete the message (Disregard)");
                        System.out.println(" - Press 2 to Store Message to send later");
                        System.out.print("Your choice: ");
                        int sendOption = sc.nextInt();
                        sc.nextLine(); // Clear buffer
                        
                        if (sendOption == 1) {
                            System.out.println("Message successfully sent");
                            System.out.println("\n--- FULL MESSAGE DETAILS ---");
                            System.out.println(tempMsg.printMessages()); // Print exact required order
                            totalMessagesSent++;
                            messageCounter++; // Increment counter for tracking
                        } else if (sendOption == 0) {
                            System.out.println("Message disregarded/deleted.");
                            // Message is not stored, counter does not increment
                        } else if (sendOption == 2) {
                            System.out.println("Message successfully stored");
                            System.out.println("\n--- FULL MESSAGE DETAILS ---");
                            System.out.println(tempMsg.printMessages());
                            messageCounter++;
                        }
                        
                    } else if (choice == 2) {
                        // Required feature fallback text
                        System.out.println("Coming Soon.");
                    } else if (choice == 3) {
                        // Output total count accumulator right before quitting the app loop
                        System.out.println("Exiting QuickChat...");
                        System.out.println("Total number of messages accumulated/sent this session: " + totalMessagesSent);
                    } else {
                        System.out.println("Invalid option, please try again.");
                    }
                }
            }
        }
    }
}