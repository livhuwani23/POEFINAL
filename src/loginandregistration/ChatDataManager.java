package loginandregistration;

import java.util.*;
import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ChatDataManager {
    private static final String DATA_FILE = "chat_data.txt";
    private static final String REPORT_FILE = "chat_report.txt";
    private List<Message> messages;
    private List<Login> users;
    
    public ChatDataManager() {
        this.messages = new ArrayList<>();
        this.users = new ArrayList<>();
        loadData();
    }
    
    public static class Message {
        private String messageText;
        private String sender;
        private String receiver;
        private LocalDateTime timestamp;
        private boolean sent;
        private boolean received;
        private boolean read;
        
        public Message(String messageText, String sender, String receiver) {
            this.messageText = messageText;
            this.sender = sender;
            this.receiver = receiver;
            this.timestamp = LocalDateTime.now();
            this.sent = true;
            this.received = false;
            this.read = false;
        }
        
        // Getters
        public String getMessageText() { return messageText; }
        public String getSender() { return sender; }
        public String getReceiver() { return receiver; }
        public LocalDateTime getTimestamp() { return timestamp; }
        public boolean isSent() { return sent; }
        public boolean isReceived() { return received; }
        public boolean isRead() { return read; }
        
        // Setters for status
        public void setReceived(boolean received) { this.received = received; }
        public void setRead(boolean read) { this.read = read; }
        
        @Override
        public String toString() {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
            return String.format("[%s] %s → %s: %s", 
                timestamp.format(formatter), sender, receiver, messageText);
        }
    }
    
    // Data management methods
    public void storeMessage(Message message) {
        messages.add(message);
        saveData();
    }
    
    public void storeUser(Login user) {
        // Check if user already exists
        Login existingUser = findUserByUsername(user.getUsername());
        if (existingUser == null) {
            users.add(user);
            saveData();
        }
    }
    
    public Login findUserByUsername(String username) {
        for (Login user : users) {
            if (user.getUsername() != null && user.getUsername().equals(username)) {
                return user;
            }
        }
        return null;
    }
    
    public List<Message> getMessages() {
        return new ArrayList<>(messages);
    }
    
    public List<Login> getUsers() {
        return new ArrayList<>(users);
    }
    
    public int getTotalUsers() {
        return users.size();
    }
    
    public int getTotalMessages() {
        return messages.size();
    }
    
    // Save data to file
    private void saveData() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(DATA_FILE))) {
            // Save users
            writer.println("USERS_START");
            for (Login user : users) {
                if (user.getUsername() != null) {
                    writer.printf("%s|%s|%s|%s|%s%n", 
                        user.getUsername(), user.getPassword(), 
                        user.getCellPhoneNumber(), user.getFirstName(), 
                        user.getLastName());
                }
            }
            writer.println("USERS_END");
            
            // Save messages
            writer.println("MESSAGES_START");
            for (Message msg : messages) {
                writer.printf("%s|%s|%s|%s|%b|%b|%b%n",
                    msg.getTimestamp(), msg.getSender(), msg.getReceiver(),
                    msg.getMessageText(), msg.isSent(), msg.isReceived(), msg.isRead());
            }
            writer.println("MESSAGES_END");
            
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }
    
    // Load data from file
    private void loadData() {
        File file = new File(DATA_FILE);
        if (!file.exists()) {
            System.out.println("No existing data file found. Starting fresh.");
            return;
        }
        
        try (Scanner scanner = new Scanner(file)) {
            String currentSection = "";
            
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                
                if (line.equals("USERS_START")) {
                    currentSection = "USERS";
                    continue;
                } else if (line.equals("USERS_END")) {
                    currentSection = "";
                    continue;
                } else if (line.equals("MESSAGES_START")) {
                    currentSection = "MESSAGES";
                    continue;
                } else if (line.equals("MESSAGES_END")) {
                    currentSection = "";
                    continue;
                }
                
                if (currentSection.equals("USERS") && !line.isEmpty()) {
                    String[] parts = line.split("\\|");
                    if (parts.length == 5) {
                        Login user = new Login(parts[3], parts[4]);
                        // Note: We would need setters in Login class to properly load users
                        // For now, we'll skip detailed user loading
                    }
                } else if (currentSection.equals("MESSAGES") && !line.isEmpty()) {
                    String[] parts = line.split("\\|");
                    if (parts.length >= 4) {
                        try {
                            Message message = new Message(parts[3], parts[1], parts[2]);
                            // Set status flags if available
                            if (parts.length > 4) {
                                message.setReceived(Boolean.parseBoolean(parts[4]));
                            }
                            if (parts.length > 5) {
                                message.setRead(Boolean.parseBoolean(parts[5]));
                            }
                            messages.add(message);
                        } catch (Exception e) {
                            System.out.println("Error loading message: " + e.getMessage());
                        }
                    }
                }
            }
            System.out.println("Data loaded: " + users.size() + " users, " + messages.size() + " messages");
            
        } catch (IOException e) {
            System.out.println("Error loading data: " + e.getMessage());
        }
    }
    
    // Task reporting
    public void displayTaskReport() {
        generateReport();
        showReportInConsole();
    }
    
    private void generateReport() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(REPORT_FILE))) {
            writer.println("=== QUICKCHAT TASK REPORT ===");
            writer.println("Generated: " + LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            writer.println();
            
            // User Statistics
            writer.println("USER STATISTICS:");
            writer.println("Total Registered Users: " + users.size());
            writer.println();
            
            if (!users.isEmpty()) {
                writer.println("REGISTERED USERS:");
                for (Login user : users) {
                    writer.println("  • " + user.getUsername() + " - " + user.getFullName());
                }
                writer.println();
            }
            
            // Message Statistics
            writer.println("MESSAGE STATISTICS:");
            writer.println("Total Messages: " + messages.size());
            
            long sentMessages = messages.stream().filter(Message::isSent).count();
            long receivedMessages = messages.stream().filter(Message::isReceived).count();
            long readMessages = messages.stream().filter(Message::isRead).count();
            
            writer.println("Sent Messages: " + sentMessages);
            writer.println("Received Messages: " + receivedMessages);
            writer.println("Read Messages: " + readMessages);
            writer.println();
            
            // Recent Messages
            writer.println("RECENT MESSAGES (Last 10):");
            int displayCount = Math.min(messages.size(), 10);
            if (displayCount > 0) {
                List<Message> recentMessages = messages.subList(
                    Math.max(0, messages.size() - displayCount), messages.size());
                
                for (int i = 0; i < recentMessages.size(); i++) {
                    writer.println((i + 1) + ". " + recentMessages.get(i).toString());
                }
            } else {
                writer.println("No messages yet.");
            }
            writer.println();
            
        } catch (IOException e) {
            System.out.println("Error generating report: " + e.getMessage());
        }
    }
    
    private void showReportInConsole() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("TASK REPORT GENERATED");
        System.out.println("=".repeat(50));
        System.out.println("Total Users: " + users.size());
        System.out.println("Total Messages: " + messages.size());
        System.out.println("Report saved to: " + REPORT_FILE);
        System.out.println("=".repeat(50));
    }
}