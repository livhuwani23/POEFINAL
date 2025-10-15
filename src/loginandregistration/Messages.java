package loginandregistration;

import javax.swing.JOptionPane;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import java.io.FileWriter;
import java.io.IOException;

public class Messages {

    private List<MessageData> messages = new ArrayList<>();
    private int totalMessagesSent = 0;

    // ===================== INNER CLASS =====================
    public static class MessageData {
        public String messageId;
        public String recipientCell;
        public String hash;

        public MessageData(String messageId, String recipientCell, String hash) {
            this.messageId = messageId;
            this.recipientCell = recipientCell;
            this.hash = hash;
        }
    }

    // ===================== GETTERS =====================
    public List<MessageData> getMessages() {
        return new ArrayList<>(messages);
    }

    public int getTotalMessagesSent() {
        return totalMessagesSent;
    }

    // ===================== VALIDATION METHODS =====================

    public boolean checkMessageID(String messageId) {
        // null is valid according to the test
        if (messageId != null && messageId.length() > 10) {
            JOptionPane.showMessageDialog(null,
                    "Message ID is too long! Must be 10 characters or less.",
                    "Invalid Message ID",
                    JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }

    // ✅ FIXED: Accepts +27 numbers with 12 total characters
    public boolean checkRecipientCell(String recipientCell) {
        if (recipientCell == null || recipientCell.length() != 12 || !recipientCell.startsWith("+27")) {
            JOptionPane.showMessageDialog(null,
                    "Invalid recipient cell number. It should start with +27 and be 12 characters long.",
                    "Invalid Recipient",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }

    // ===================== HASH CREATION =====================

    public String createMessageHash(String messageText) {
        try {
            if (messageText == null) {
                messageText = ""; // Handle null safely
            }

            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = digest.digest(messageText.getBytes());
            StringBuilder hexString = new StringBuilder();
            for (byte b : hashBytes) {
                hexString.append(String.format("%02x", b));
            }
            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            JOptionPane.showMessageDialog(null,
                    "Error generating message hash: " + e.getMessage(),
                    "Hash Error",
                    JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }

    // ===================== STORAGE =====================

    public boolean storeMessage(String messageId, String recipientCell, String messageText) {
        if (!checkMessageID(messageId) || !checkRecipientCell(recipientCell)) {
            return false;
        }

        String messageHash = createMessageHash(messageText);
        MessageData messageData = new MessageData(messageId, recipientCell, messageHash);
        messages.add(messageData);

        simulateJsonStorage();
        return true;
    }

    private void simulateJsonStorage() {
        try (FileWriter writer = new FileWriter("messages.json")) {
            writer.write("[\n");
            for (int i = 0; i < messages.size(); i++) {
                MessageData msg = messages.get(i);
                writer.write("  {\n");
                writer.write("    \"messageId\": \"" + msg.messageId + "\",\n");
                writer.write("    \"recipientCell\": \"" + msg.recipientCell + "\",\n");
                writer.write("    \"hash\": \"" + msg.hash + "\"\n");
                writer.write("  }");
                if (i < messages.size() - 1) writer.write(",");
                writer.write("\n");
            }
            writer.write("]");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null,
                    "Error saving messages: " + e.getMessage(),
                    "File Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // ===================== MESSAGE LOGIC =====================

    public void sendMessage(String messageText) {
        String[] options = {"Send", "Store", "Discard"};
        int choice = JOptionPane.showOptionDialog(null,
                "What do you want to do with the message?",
                "Message Options",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[0]);

        if (choice == 0) { // Send
            storeMessageWithInput(messageText);
            totalMessagesSent++;
            JOptionPane.showMessageDialog(null, "Message Sent Successfully!");
        } else if (choice == 1) { // Store
            storeMessageWithInput(messageText);
            JOptionPane.showMessageDialog(null, "Message Stored Successfully!");
        } else {
            JOptionPane.showMessageDialog(null, "Message Discarded.");
        }
    }

    private void storeMessageWithInput(String messageText) {
        String messageId = JOptionPane.showInputDialog("Enter Message ID (max 10 characters):");
        String recipientCell = JOptionPane.showInputDialog("Enter Recipient Cell (must start with +27):");
        storeMessage(messageId, recipientCell, messageText);
    }

    // ===================== OUTPUT =====================

    public void printMessages() {
        if (messages.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No messages have been sent.");
        } else {
            StringBuilder sb = new StringBuilder();
            for (MessageData msg : messages) {
                sb.append("Message ID: ").append(msg.messageId)
                        .append(", Recipient: ").append(msg.recipientCell)
                        .append(", Hash: ").append(msg.hash)
                        .append("\n");
            }
            JOptionPane.showMessageDialog(null, sb.toString(), "Stored Messages", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    public int returnTotalMessages() {
        return totalMessagesSent;
    }
}
