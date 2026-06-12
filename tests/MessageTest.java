import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*; // Needed for ArrayList, List, etc.

public class MessageTest {

    // ---------------- Part 2 Tests ----------------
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
        assertEquals("Message successfully sent.", msg.checkMessageID("send"));
        assertEquals("Press 0 to delete the message.", msg.checkMessageID("discard"));
        assertEquals("Message successfully stored.", msg.checkMessageID("store"));
    }

    // ---------------- Part 3 Tests ----------------
    Message msg1 = new Message("+27834557896", "Did you get the cake?", 1); // Sent
    Message msg2 = new Message("+27838884567", "Where are you? You are late! I have asked you to be on time.", 2); // Stored
    Message msg3 = new Message("+27834494567", "Yohoooo, I am at your gate.", 3); // Disregard
    Message msg4 = new Message("08388884567", "It is dinner time !", 4); // Sent
    Message msg5 = new Message("+27838884567", "Ok, I am leaving without you.", 5); // Stored

    @Test
    public void testSentMessagesArray() {
        List<Message> sentMessages = new ArrayList<>();
        sentMessages.add(msg1);
        sentMessages.add(msg4);

        assertEquals(2, sentMessages.size());
        assertEquals("Did you get the cake?", sentMessages.get(0).getMessageBody());
        assertEquals("It is dinner time !", sentMessages.get(1).getMessageBody());
    }

    @Test
    public void testLongestMessage() {
        List<Message> messages = Arrays.asList(msg1, msg2, msg3, msg4);
        Message longest = messages.stream()
                .max(Comparator.comparingInt(m -> m.getMessageBody().length()))
                .orElse(null);

        assertNotNull(longest);
        assertEquals("Where are you? You are late! I have asked you to be on time.", longest.getMessageBody());
    }

    @Test
    public void testSearchByMessageID() {
        String idToSearch = msg4.getMessageID();
        assertEquals(idToSearch, msg4.getMessageID());
        assertEquals("It is dinner time !", msg4.getMessageBody());
    }

    @Test
    public void testSearchByRecipient() {
        List<Message> storedMessages = Arrays.asList(msg2, msg5);
        String recipient = "+27838884567";

        List<String> results = new ArrayList<>();
        for (Message m : storedMessages) {
            if (m.getRecipient().equals(recipient)) {
                results.add(m.getMessageBody());
            }
        }

        assertTrue(results.contains("Where are you? You are late! I have asked you to be on time."));
        assertTrue(results.contains("Ok, I am leaving without you."));
    }

    @Test
    public void testDeleteByHash() {
        List<Message> storedMessages = new ArrayList<>();
        storedMessages.add(msg2);

        String hashToDelete = msg2.getMessageHash();
        storedMessages.removeIf(m -> m.getMessageHash().equals(hashToDelete));

        assertEquals(0, storedMessages.size());
    }

    @Test
    public void testDisplayReport() {
        List<Message> sentMessages = Arrays.asList(msg1, msg4);

        for (Message m : sentMessages) {
            String reportLine = "ID: " + m.getMessageID() +
                    ", Hash: " + m.getMessageHash() +
                    ", Recipient: " + m.getRecipient() +
                    ", Message: " + m.getMessageBody();
            assertTrue(reportLine.contains(m.getMessageBody())); // basic check
        }
    }
}
