/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prog5121_poe_p1;

/**
 *
 * @author Student
 */
import org.junit.Test;

public class MessageTest {

    // Test Case for Message Length Success
    @Test
    public void testValidateMessageLengthSuccess() {
        Message msg = new Message("00000", 0, "+27718693002", "Valid short message.");
        String expected = "Message ready to send.";
        org.junit.Assert.assertEquals(expected, msg.validateMessageLength());
    }

    // Test Case for Message Length Failure
    @Test
    public void testValidateMessageLengthFailure() {
        String longContent = "This message is intentionally designed to be extremely long "
                + "in order to trigger the failure condition of the validation method. "
                + "It needs to exceed two hundred and fifty characters completely so that "
                + "the logic calculates the excess amount accurately and returns the failure string.";
        
        Message msg = new Message("00000", 0, "+27718693002", longContent);
        int excess = longContent.length() - 250;
        String expected = "Message exceeds 250 characters by " + excess + "; please reduce the size.";
        org.junit.Assert.assertEquals(expected, msg.validateMessageLength());
    }

    // Test Case for Recipient Number Success
    @Test
    public void testCheckRecipientCellSuccess() {
        Message msg = new Message("00000", 0, "+27718693002", "Hello Mike");
        String expected = "Cell phone number successfully captured.";
        org.junit.Assert.assertEquals(expected, msg.checkRecipientCell());
    }

    // Test Case for Recipient Number Failure
    @Test
    public void testCheckRecipientCellFailure() {
        Message msg = new Message("00000", 0, "12345", "Hello Mike");
        String expected = "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        org.junit.Assert.assertEquals(expected, msg.checkRecipientCell());
    }

    // Test Case for Message Hash generation matching Test Case 1
    @Test
    public void testCreateMessageHash() {
        Message msg = new Message("00000", 0, "+27718693002", "Hi Mike, can you join us for dinner tonight?");
        String expected = "00:0:HITONIGHT";
        org.junit.Assert.assertEquals(expected, msg.createMessageHash());
    }
}
    

