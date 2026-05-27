/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ST10457448
 */
public class Message {
    // Attributes required by your Part 2 document
    private String messageID;         
    private int messageNumber;        
    private String recipientCell;     
    private String messageContent;    
    private String messageHash;       

    // Constructor to build a message object
    public Message(String messageID, int messageNumber, String recipientCell, String messageContent) {
        this.messageID = messageID;
        this.messageNumber = messageNumber;
        this.recipientCell = recipientCell;
        this.messageContent = messageContent;
        this.messageHash = createMessageHash(); 
    }

    // 1. Checks that the ID length is valid
    public boolean checkMessageID() {
        return this.messageID.length() <= 10;
    }

    // 2. Checks phone format
    public String checkRecipientCell() {
        if ((recipientCell.startsWith("+27") && recipientCell.length() == 12) || 
            (recipientCell.startsWith("0") && recipientCell.length() == 10)) {
            return "Cell phone number successfully captured.";
        } else {
            return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        }
    }

    // 3. Autogenerates the special required Hash (e.g., 00:0:HITONIGHT)
    public String createMessageHash() {
        String firstTwoID = messageID.substring(0, 2);
        String trimmed = messageContent.trim();
        String firstWord = trimmed.split(" ")[0];
        String lastWord = trimmed.substring(trimmed.lastIndexOf(" ") + 1).replaceAll("[?.!]", "");
        
        String rawHash = firstTwoID + ":" + messageNumber + ":" + firstWord + lastWord;
        return rawHash.toUpperCase();
    }

    // 4. Validates text character limits
    public String validateMessageLength() {
        if (messageContent.length() <= 250) {
            return "Message ready to send.";
        } else {
            int excess = messageContent.length() - 250;
            return "Message exceeds 250 characters by " + excess + "; please reduce the size.";
        }
    }

    // 5. Formats the full printing string for the screen
    public String printMessages() {
        return "Message ID: " + messageID + "\n" +
               "Message Hash: " + messageHash + "\n" +
               "Recipient: " + recipientCell + "\n" +
               "Message: " + messageContent;
    }
}
    

    