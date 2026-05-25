

        /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.part2;

/**
 *
 * @author Student
 */
import java.util.Scanner;
import java.util.Random;
public class Part2 {

    public static void main(String[] args) {
      
        Scanner input = new Scanner(System.in);
        Login loginSystem = new Login();
        Message messageSystem = new Message();
        Random random = new Random();

        System.out.println("--- QUICK CHAT REGISTRATION ---");
        System.out.print("Enter First Name: ");
        String fName = input.nextLine();
        System.out.print("Enter Last Name: ");
        String lName = input.nextLine();
        System.out.print("Enter Username: ");
        String user = input.nextLine();
        System.out.print("Enter Password: ");
        String pwd = input.nextLine();
        System.out.print("Enter Cell Phone Number (e.g., +27838968976): ");
        String cell = input.nextLine();

        // Process validation rules
        String regResponse = loginSystem.registerUser(user, pwd, cell, fName, lName);
        System.out.println("\n" + regResponse);

        // Terminate app if core account setup constraints fail
        if (regResponse.contains("not correctly formatted") || regResponse.contains("incorrectly formatted")) {
            System.out.println("Registration failed. Please restart the app and fix formatting errors.");
            return;
        }

        // Authentication Phase
        boolean authenticated = false;
        System.out.println("\n--- QUICK CHAT LOGIN ---");
        while (!authenticated) {
            System.out.print("Enter Username: ");
            String loginUser = input.nextLine();
            System.out.print("Enter Password: ");
            String loginPwd = input.nextLine();

            authenticated = loginSystem.loginUser(loginUser, loginPwd);
            System.out.println(loginSystem.returnLoginStatus(authenticated));
           
            if (!authenticated) {
                System.out.println("Please try authenticating again.\n");
            }
        }

        // Enter Primary Feature Routing Space
        System.out.println("\nWelcome to QuickChat."); 
        boolean runApplication = true;
       
        while (runApplication) {
            System.out.println("\nSelect an option:");
            System.out.println("1) Send Messages");
            System.out.println("2) Show recently sent messages");
            System.out.println("3) Quit");
            System.out.print("Choice: ");
           
            int menuChoice = 0;
            if (input.hasNextInt()) {
                menuChoice = input.nextInt();
                input.nextLine(); // Clear scanner buffer
            } else {
                input.nextLine(); // Clear bad non-integer data
                System.out.println("Please enter a valid numeric choice.");
                continue;
            }

            switch (menuChoice) {
                case 1:
                    System.out.print("How many messages do you wish to enter? ");
                    int totalMessages = input.nextInt();
                    input.nextLine(); // Buffer clear

                    int messagesProcessed = 0;
                    StringBuilder reportSummary = new StringBuilder("\n--- SENT MESSAGES REPORT ---\n");

                    for (int i = 0; i < totalMessages; i++) {
                        System.out.println("\nConfiguring Message " + (i + 1) + " of " + totalMessages);
                       
                        // Generate dynamic 10 digit ID
                        long trackingNum = 1000000000L + (long)(random.nextDouble() * 9000000000L);
                        String messageID = String.valueOf(trackingNum);

                        System.out.print("Enter Recipient Cell Number (e.g. +27718693002): ");
                        String recipient = input.nextLine();
                        String cellCheck = messageSystem.checkRecipientCell(recipient);
                        System.out.println(cellCheck);

                        System.out.print("Enter Message (max 250 characters): ");
                        String text = input.nextLine();

                        if (text.length() > 250) {
                            System.out.println("Please enter a message of less than 250 characters.");
                            i--; // Re-run index to correct input mistake
                            continue;
                        } else {
                            System.out.println("Message sent");
                        }

                        // Derive Hash Identity
                        String messageHash = messageSystem.createMessageHash(messageID, i, text);

                        // Route Handling Actions
                        System.out.println("Choose processing operation:");
                        System.out.println("1) Send Message");
                        System.out.println("2) Disregard Message");
                        System.out.println("3) Store Message to send later");
                        System.out.print("Selection: ");
                        int action = input.nextInt();
                        input.nextLine(); // Buffer clear

                        System.out.println(messageSystem.sentMessage(action));

                        // Only track/report messages that aren't deleted outright via option 2
                        if (action == 1 || action == 3) {
                            messagesProcessed++;
                            reportSummary.append(String.format("ID: %s | Hash: %s | Recipient: %s | Message: %s\n",
                                    messageID, messageHash, recipient, text));
                        }
                    }

                    // Print final transaction logs
                    System.out.println(reportSummary.toString());
                    System.out.println("Total messages processed in this batch: " + messagesProcessed);
                    break;

                case 2:
                    System.out.println("Coming Soon.");
                    break;

                case 3:
                    System.out.println("Exiting Application. Goodbye!");
                    runApplication = false;
                    break;

                default:
                    System.out.println("Invalid numeric choice. Select options 1 through 3.");
                    break;
            }
        }
        input.close();
    }
}
    

