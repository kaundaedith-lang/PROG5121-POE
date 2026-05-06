import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MessageTest {

    @Test
    public void testMessageLengthSuccess() {
        Message msg = new Message("+27718693002", "Hi Mike, can you join us for dinner tonight?", 1);
        assertEquals("Message ready to send.", msg.checkMessageLength());
    }

    @Test
    public void testMessageLengthFailure() {
        String longMessage = "A".repeat(260);
        Message msg = new Message("+27718693002", longMessage, 1);
        assertTrue(msg.checkMessageLength().contains("Message exceeds 250 characters"));
    }

    @Test
    public void testRecipientSuccess() {
        Message msg = new Message("+27718693002", "Hello", 1);
        assertEquals("Cell phone number successfully captured.", msg.checkRecipientCell());
    }


    @Test
    public void testRecipientFailureMissingPlus() {
        Message msg = new Message("08575975889", "Hello", 1);
        assertEquals("Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.", msg.checkRecipientCell());
    }

    @Test
    public void testRecipientFailureTooLong() {
        Message msg = new Message("+27718693002123", "Hello", 1); // 14 chars
        assertEquals("Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.", msg.checkRecipientCell());
    }

    @Test
    public void testMessageHash() {
        Message msg = new Message("+27718693002", "Hi Mike, can you join us for dinner tonight?", 1);
        String hash = msg.createMessageHash();
        assertTrue(hash.contains("HITONIGHT")); // flexible check since ID prefix varies
    }

    @Test
    public void testSendMessageOptions() {
        Message msg = new Message("+27718693002", "Hello", 1);
        assertEquals("Message successfully sent.", msg.sendMessage("send"));
        assertEquals("Press 0 to delete the message.", msg.sendMessage("discard"));
        assertEquals("Message successfully stored.", msg.sendMessage("store"));
    }
}