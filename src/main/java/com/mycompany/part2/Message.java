/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.part2;

/**
 *
 * @author Student
 */

import java.util.regex.Pattern;
public class Message {
      // Checks that the message ID is no more than 10 characters long
    public boolean checkMessageID(String messageID) {
        return messageID != null && messageID.length() <= 10;
    }

    // Reuses phone number structure formatting for recipient data validation
    public String checkRecipientCell(String cellNumber) {
        String regex = "^\\+27\\d{9}$";
        if (Pattern.matches(regex, cellNumber)) {
            return "Cell phone number successfully captured.";
        } else {
            return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        }
    }

    // Autogenerates a stylized uppercase tracker hash
    public String createMessageHash(String messageID, int messageNumber, String messageText) {
        String firstTwoId = messageID.substring(0, Math.min(2, messageID.length()));
       
        // Split text into words to isolate boundaries safely
        String[] words = messageText.trim().split("\\s+");
        String firstWord = words.length > 0 ? words[0] : "";
        String lastWord = words.length > 0 ? words[words.length - 1] : "";
       
        // Strip punctuation trailing or leading the extracted words
        firstWord = firstWord.replaceAll("[^a-zA-Z0-9]", "");
        lastWord = lastWord.replaceAll("[^a-zA-Z0-9]", "");
       
        String rawHash = firstTwoId + ":" + messageNumber + ":" + firstWord + lastWord;
        return rawHash.toUpperCase();
    }

    // Resolves output messaging matching selected user actions
    public String sentMessage(int choice) {
        switch (choice) {
            case 1:
                return "Message successfully sent.";
            case 2:
                return "Press 0 to delete the message.";
            case 3:
                return "Message successfully stored.";
            default:
                return "Invalid option selected.";
        }
    }
}
