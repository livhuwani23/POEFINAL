package loginandregistration;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class ChatApplication extends JFrame {
    private Login currentUser;
    private ChatDataManager dataManager;
    
    private JTextArea txtMessageArea;
    private JTextField txtRecipient, txtMessage;
    private JButton btnSend, btnShowRecent, btnTaskReport, btnLogout;
    private JLabel lblStatus;

    public ChatApplication(Login user) {
        this.currentUser = user;
        this.dataManager = new ChatDataManager();
        
        initializeGUI();
        loadExistingMessages();
        updateStatus("Ready to chat! Logged in as: " + user.getUsername());
    }
    
    private void initializeGUI() {
        setTitle("QuickChat - Welcome " + currentUser.getFullName());
        setSize(600, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        
        // Create components
        txtMessageArea = new JTextArea();
        txtMessageArea.setEditable(false);
        txtMessageArea.setLineWrap(true);
        txtMessageArea.setWrapStyleWord(true);
        
        txtRecipient = new JTextField(10);
        txtMessage = new JTextField(20);
        
        btnSend = new JButton("Send");
        btnShowRecent = new JButton("Show Recent");
        btnTaskReport = new JButton("Task Report");
        btnLogout = new JButton("Logout");
        
        lblStatus = new JLabel("Status: Ready");
        
        // Setup layout
        setupLayout();
        setupEventHandlers();
    }
    
    private void setupLayout() {
        // Top panel
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.add(new JLabel("Welcome to QuickChat, " + currentUser.getFullName() + "!"));
        add(topPanel, BorderLayout.NORTH);
        
        // Center - Message area
        JScrollPane scrollPane = new JScrollPane(txtMessageArea);
        scrollPane.setPreferredSize(new Dimension(580, 300));
        add(scrollPane, BorderLayout.CENTER);
        
        // Input panel
        JPanel inputPanel = new JPanel(new FlowLayout());
        inputPanel.add(new JLabel("To:"));
        inputPanel.add(txtRecipient);
        inputPanel.add(new JLabel("Message:"));
        inputPanel.add(txtMessage);
        inputPanel.add(btnSend);
        add(inputPanel, BorderLayout.SOUTH);
        
        // Bottom panel - buttons and status
        JPanel bottomPanel = new JPanel(new BorderLayout());
        
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(btnShowRecent);
        buttonPanel.add(btnTaskReport);
        buttonPanel.add(btnLogout);
        
        bottomPanel.add(lblStatus, BorderLayout.WEST);
        bottomPanel.add(buttonPanel, BorderLayout.EAST);
        
        add(bottomPanel, BorderLayout.NORTH);
    }
    
    private void setupEventHandlers() {
        btnSend.addActionListener(e -> sendMessage());
        btnShowRecent.addActionListener(e -> showRecentMessages());
        btnTaskReport.addActionListener(e -> generateTaskReport());
        btnLogout.addActionListener(e -> logout());
        
        // Press Enter to send message
        txtMessage.addActionListener(e -> sendMessage());
    }
    
    private void sendMessage() {
        String recipient = txtRecipient.getText().trim();
        String messageText = txtMessage.getText().trim();
        
        // Validation
        if (recipient.isEmpty()) {
            showError("Please enter a recipient!");
            return;
        }
        
        if (messageText.isEmpty()) {
            showError("Please enter a message!");
            return;
        }
        
        try {
            // Create and store message
            ChatDataManager.Message message = new ChatDataManager.Message(
                messageText, currentUser.getUsername(), recipient);
            
            // Store in data manager
            dataManager.storeMessage(message);
            
            // Display in text area immediately
            displayMessageInArea(message);
            
            // Clear message field
            txtMessage.setText("");
            
            updateStatus("✓ Message sent to " + recipient);
            
        } catch (Exception ex) {
            showError("Error: " + ex.getMessage());
        }
    }
    
    private void displayMessageInArea(ChatDataManager.Message message) {
        String displayText = String.format("[%s] To %s: %s\n",
            message.getTimestamp().format(java.time.format.DateTimeFormatter.ofPattern("HH:mm")),
            message.getReceiver(),
            message.getMessageText());
        
        txtMessageArea.append(displayText);
        
        // Auto-scroll to bottom
        txtMessageArea.setCaretPosition(txtMessageArea.getDocument().getLength());
    }
    
    private void loadExistingMessages() {
        List<ChatDataManager.Message> messages = dataManager.getMessages();
        if (!messages.isEmpty()) {
            txtMessageArea.append("=== PREVIOUS MESSAGES ===\n");
            for (ChatDataManager.Message msg : messages) {
                displayMessageInArea(msg);
            }
            txtMessageArea.append("=== END PREVIOUS MESSAGES ===\n\n");
        }
    }
    
    private void showRecentMessages() {
        List<ChatDataManager.Message> messages = dataManager.getMessages();
        
        if (messages.isEmpty()) {
            txtMessageArea.setText("No messages yet.\n");
            return;
        }
        
        txtMessageArea.setText("=== RECENT MESSAGES ===\n\n");
        int count = Math.min(messages.size(), 10);
        int start = messages.size() - count;
        
        for (int i = start; i < messages.size(); i++) {
            displayMessageInArea(messages.get(i));
        }
        
        updateStatus("Showing " + count + " recent messages");
    }
    
    private void generateTaskReport() {
        dataManager.displayTaskReport();
        updateStatus("Task report generated!");
        JOptionPane.showMessageDialog(this, 
            "Task Report Generated!\nCheck 'chat_report.txt' for details.",
            "Success", 
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void logout() {
        int confirm = JOptionPane.showConfirmDialog(this,
            "Logout?", "Confirm", JOptionPane.YES_NO_OPTION);
            
        if (confirm == JOptionPane.YES_OPTION) {
            new LoginAndRegistration().setVisible(true);
            this.dispose();
        }
    }
    
    private void updateStatus(String message) {
        lblStatus.setText("Status: " + message);
        System.out.println("DEBUG: " + message); // Console debugging
    }
    
    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }
}