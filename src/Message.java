public class Message {
    private String messageID;
    private String recipient;
    private String messageBody;
    private int messageNumber;
    private static int totalMessages = 0;

    // Constructor
    public Message(String recipient, String messageBody, int messageNumber) {
        this.messageID = generateMessageID();
        this.recipient = recipient;
        this.messageBody = messageBody;
        this.messageNumber = messageNumber;
    }

    // Generate random 10-digit ID
    private String generateMessageID() {
        long id = (long)(Math.random() * 1_000_000_0000L);
        return String.format("%010d", id);
    }

    // Validation methods
    public boolean checkMessageID() {
        return messageID.length() <= 10;
    }

    public String checkRecipientCell() {
        if (recipient.length() <= 10 && recipient.startsWith("+")) {
            return "Cell phone number successfully captured.";
        } else {
            return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        }
    }
    public String checkMessageLength() {
        if (messageBody.length() <= 250) {
            return "Message ready to send.";
        } else {
            int excess = messageBody.length() - 250;
            return "Message exceeds 250 characters by " + excess + "; please reduce the size.";
        }
    }

    // Create hash
    public String createMessageHash() {
        String[] words = messageBody.split(" ");
        String firstWord = words[0];
        String lastWord = words[words.length - 1];
        return (messageID.substring(0, 2) + ":" + messageNumber + ":" + firstWord + lastWord).toUpperCase();
    }

    // Lifecycle
    public String sendMessage(String option) {
        switch(option) {
            case "send":
                totalMessages++;
                return "Message successfully sent.";
            case "discard":
                return "Press 0 to delete the message.";
            case "store":
                return "Message successfully stored.";
            default:
                return "Invalid option.";
        }
    }
    public static int returnTotalMessages() {
        return totalMessages;
    }

    public String printMessage() {
        return "Message ID: " + messageID + "\n" +
                "Message Hash: " + createMessageHash() + "\n" +
                "Recipient: " + recipient + "\n" +
                "Message: " + messageBody;
    }

    // TODO: Implement JSON storage in storeMessage()
    public void storeMessage() {
        // Research: use a JSON library like Gson or Jackson
    }
}


