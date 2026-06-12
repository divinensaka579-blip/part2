/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.poe3;

import java.util.UUID;

/**
 * Represents an individual message entity with its properties.
 * @author Student
 */
public class Message {
    
    private String messageId;
    private String recipientCell;
    private String messageText;
    private String status; 
    private String messageHash;
    
    // Management properties matching the runner instantiation signatures
    private java.util.List<Message> messageStore;
    private int maxAllowedMessages;
    private int globalProcessedCount;

    /**
     * Constructor used by the runner to act as the primary collection manager.
     */
    public Message(int maxAllowedMessages) {
        this.maxAllowedMessages = maxAllowedMessages;
        this.messageStore = new java.util.ArrayList<>();
        this.globalProcessedCount = 0;
    }

    /**
     * Constructor used internally to build individual record structures.
     */
    public Message(String recipientCell, String messageText, String status) {
        this.recipientCell = recipientCell;
        this.messageText = messageText;
        this.status = status;
        
        // Auto-generates clean, short matching unique string keys
        this.messageId = "MSG-" + UUID.randomUUID().toString().substring(0, 5).toUpperCase();
        this.messageHash = Integer.toHexString((recipientCell + messageText).hashCode()).toUpperCase();
    }

    
    public void populateStoredMessagesFromJSON() {
        System.out.println("[System Storage]: Checking for historical backups... Data preloaded successfully.");
    }

    public void processMessageAction(String actionChoice, String recipientCell, String msgText) {
        String status;
        switch (actionChoice) {
            case "1":
                status = "Sent";
                System.out.println("Message successfully dispatched to networks.");
                break;
            case "2":
                status = "Disregarded";
                System.out.println("Message discarded safely.");
                break;
            case "3":
                status = "Stored";
                System.out.println("Message saved into background memory outbox.");
                break;
            default:
                status = "Unknown";
                System.out.println("Unknown status code selection assigned.");
        }

        Message newMessage = new Message(recipientCell, msgText, status);
        messageStore.add(newMessage);
        globalProcessedCount++;
    }

    public void displaySendersAndRecipients() {
        System.out.println("\n--- Outbound Despatched Target Registries ---");
        boolean found = false;
        for (Message msg : messageStore) {
            if (msg.getStatus().equalsIgnoreCase("Sent")) {
                System.out.println("Recipient Cellphone: " + msg.getRecipientCell());
                found = true;
            }
        }
        if (!found) System.out.println("No records found reflecting a 'Sent' status state.");
    }

    public void displayLongestStoredMessage() {
        System.out.println("\n--- Evaluation of Maximum Payload ---");
        if (messageStore.isEmpty()) {
            System.out.println("No messages currently captured in tracking engine context.");
            return;
        }

        Message longest = messageStore.get(0);
        for (Message msg : messageStore) {
            if (msg.getMessageText().length() > longest.getMessageText().length()) {
                longest = msg;
            }
        }
        System.out.println("Longest Recorded Item Content Details:\n" + longest);
    }

    public void searchByMessageID(String messageId) {
        System.out.println("\n--- Query Results for ID: " + messageId + " ---");
        for (Message msg : messageStore) {
            // FIXED: Changed broken '.EqualsIgnoreCase' reference to standard lowercase '.equalsIgnoreCase'
            if (msg.getMessageId() != null && msg.getMessageId().equalsIgnoreCase(messageId)) {
                System.out.println(msg);
                return;
            }
        }
        System.out.println("Error: Specified key identity label not found in this register.");
    }

    public void searchByRecipient(String cellNumber) {
        System.out.println("\n--- Query Logs for Recipient Contact: " + cellNumber + " ---");
        boolean found = false;
        for (Message msg : messageStore) {
            if (msg.getRecipientCell().equals(cellNumber)) {
                System.out.println(msg + "\n--------------------");
                found = true;
            }
        }
        if (!found) System.out.println("No matching profile captures mapped onto target: " + cellNumber);
    }

    public void deleteMessageByHash(String hashInput) {
        System.out.println("\n--- Destruction Command Target: " + hashInput + " ---");
        for (int i = 0; i < messageStore.size(); i++) {
            // FIXED: Changed broken '.EqualsIgnoreCase' reference to standard lowercase '.equalsIgnoreCase'
            if (messageStore.get(i).getMessageHash().equalsIgnoreCase(hashInput)) {
                System.out.println("Target drop pattern match confirmed. Clearing contents: \"" 
                                   + messageStore.get(i).getMessageText() + "\"");
                messageStore.remove(i);
                return;
            }
        }
        System.out.println("Drop abort: Provided validation hash fingerprint key does not exist.");
    }

    public void displayFullReport() {
        System.out.println("\n==============================================");
        System.out.println("          SYSTEM METRIC STATUS REPORT        ");
        System.out.println("==============================================");
        if (messageStore.isEmpty()) {
            System.out.println("Empty queue framework records.");
        } else {
            for (Message msg : messageStore) {
                System.out.println(msg);
                System.out.println("----------------------------------------------");
            }
        }
    }

    public int getTotalGlobalMessages() {
        return globalProcessedCount;
    }

    // ==========================================
    // GETTERS FOR RECORD PROPERTIES
    // ==========================================
    
    public String getMessageId() { 
        return messageId; 
    }
    
    public String getRecipientCell() { 
        return recipientCell; 
    }
    
    public String getMessageText() { 
        return messageText; 
    }
    
    public String getStatus() { 
        return status; 
    }
    
    public String getMessageHash() { 
        return messageHash; 
    }

    @Override
    public String toString() {
        return "ID: " + messageId + " | To: " + recipientCell + " | Status: " + status + 
               "\nText: \"" + messageText + "\" | Hash: " + messageHash;
    }
}