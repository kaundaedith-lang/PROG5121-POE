import java.util.UUID;

class message {
    private String recipient;
    private String body;
    private String sender; // optional, can be set to current user
    private String messageID;
    private String messageHash;
    private int messageNumber;
    private static int totalMessages = 0;

    // Constructor
    public message(String recipient, String body, int messageNumber) {
        this.recipient = recipient;
        this.body = body;
        this.messageNumber = messageNumber;
        this.messageID = generateMessageID();
        this.messageHash = generateMessageHash();
    }

    //  Getters for Part 3
    public String getRecipient() {
        return recipient;
    }

    public String getBody() {
        return body;
    }

    public String getSender() {
        return sender;
    } // optional, set when needed

    public String getMessageID() {
        return messageID;
    }

    public String getMessageHash() {
        return messageHash;
    }

    // Validation methods
    public String checkRecipientCell() {
        if (recipient.startsWith("+27") && recipient.length() >= 11) {
            return "Recipient number is valid.";
        } else {
            return "Recipient number is invalid.";
        }
    }

    public String checkMessageLength() {
        if (body.length() <= 250) {
            return "Message length is valid.";
        } else {
            return "Message length exceeds 250 characters.";
        }
    }

    // Lifecycle
    public String sendMessage(String action) {
        switch (action) {
            case "send":
                totalMessages++;
                return "Message sent successfully.";
            case "discard":
                return "Message discarded.";
            case "store":
                return "Message stored.";
            default:
                return "Invalid action.";
        }
    }

    // Print details
    public String printMessage() {
        return "Message ID: " + messageID +
                "\nMessage Hash: " + messageHash +
                "\nRecipient: " + recipient +
                "\nMessage: " + body;
    }

    // Generate ID
    private String generateMessageID() {
        return UUID.randomUUID().toString().substring(0, 10); // 10-digit ID
    }

    // Generate Hash
    protected String generateMessageHash() {
        String[] words = body.split(" ");
        String firstWord = words.length > 0 ? words[0] : "";
        String lastWord = words.length > 1 ? words[words.length - 1] : "";
        return messageID + "-" + messageNumber + "-" + firstWord + "-" + lastWord;
    }

    // Total messages
    public static int returnTotalMessages() {
        return totalMessages;
    }

    //  Placeholder for JSON storage
    // Later you’ll use Gson or Jackson here
    public String toJson() {
        return "{ \"id\":\"" + messageID + "\", " +
                "\"hash\":\"" + messageHash + "\", " +
                "\"recipient\":\"" + recipient + "\", " +
                "\"message\":\"" + body + "\" }";
    }
}
