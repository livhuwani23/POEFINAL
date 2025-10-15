
package loginandregistration;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

/**
 * Chat Application for Part 2 - Messaging System
 */
public class ChatApplication extends JFrame {
    private Login user;
    private ArrayList<String> messages;
    private JTextArea txtMessageArea;
    private JTextField txtRecipient, txtMessage;
    private JButton btnSend, btnShowMessages, btnQuit;
    
    public ChatApplication(Login user) {
        this.user = user;
        this.messages = new ArrayList<>();
        
        setTitle("QuickChat - Welcome " + user.getFullName());
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        initializeComponents();
    }
    
    private void initializeComponents() {
        setLayout(new BorderLayout());
        
        // Title
        JLabel lblTitle = new JLabel("Welcome to QuickChat", JLabel.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 18));
        add(lblTitle, BorderLayout.NORTH);
        
        // Center - Message area
        txtMessageArea = new JTextArea();
        txtMessageArea.setEditable(false);
        txtMessageArea.setBackground(new Color(240, 240, 240));
        JScrollPane scrollPane = new JScrollPane(txtMessageArea);
        add(scrollPane, BorderLayout.CENTER);
        
        // South - Input panel
        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 5, 5));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        inputPanel.add(new JLabel("Recipient Phone:"));
        txtRecipient = new JTextField();
        inputPanel.add(txtRecipient);
        
        inputPanel.add(new JLabel("Message:"));
        txtMessage = new JTextField();
        inputPanel.add(txtMessage);
        
        btnSend = new JButton("Send Message");
        inputPanel.add(btnSend);
        
        add(inputPanel, BorderLayout.SOUTH);
        
        // East - Menu panel
        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(new BoxLayout(menuPanel, BoxLayout.Y_AXIS));
        menuPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        btnShowMessages = new JButton("Show Recent Messages");
        btnQuit = new JButton("Quit");
        
        menuPanel.add(btnShowMessages);
        menuPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        menuPanel.add(btnQuit);
        
        add(menuPanel, BorderLayout.EAST);
        
        // Event handlers
        btnSend.addActionListener(e -> sendMessage());
        btnShowMessages.addActionListener(e -> showRecentMessages());
        btnQuit.addActionListener(e -> System.exit(0));
        
        txtMessageArea.setText("Welcome " + user.getFullName() + " to QuickChat!\n\n" +
                             "You can now send messages to your contacts.\n" +
                             "Recent messages will be displayed here.\n\n");
    }
    
    private void sendMessage() {
        String recipient = txtRecipient.getText().trim();
        String messageText = txtMessage.getText().trim();
        
        if (recipient.isEmpty() || messageText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter both recipient and message!");
            return;
        }
        
        // Create message string
        String message = "To: " + recipient + " | Message: " + messageText + " | Status: Sent ✓";
        messages.add(message);
        
        // Update message area
        txtMessageArea.append("Sent to " + recipient + ": " + messageText + "\n");
        
        // Clear input fields
        txtRecipient.setText("");
        txtMessage.setText("");
        
        JOptionPane.showMessageDialog(this, "Message sent successfully!");
    }
    
    private void showRecentMessages() {
        if (messages.isEmpty()) {
            txtMessageArea.setText("No messages sent yet.\n");
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append("=== Recent Messages ===\n\n");
            
            for (int i = 0; i < messages.size(); i++) {
                sb.append((i + 1) + ". " + messages.get(i) + "\n");
            }
            
            txtMessageArea.setText(sb.toString());
        }
        
        txtMessageArea.append("\nNote: Full message history features coming soon!");
    }
}
