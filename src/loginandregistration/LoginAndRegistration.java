/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package loginandregistration;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

/**
 * Main application class for Login and Registration
 * AI Tool Used: ChatGPT for regex pattern assistance
 * Reference: OpenAI. (2023). ChatGPT (Version 3.5) [Large language model]. https://chat.openai.com
 */
public class LoginAndRegistration extends JFrame {
    private JPanel loginPanel, registerPanel;
    private JTextField txtLoginUsername, txtRegFirstName, txtRegLastName, txtRegUsername, txtRegCell;
    private JPasswordField txtLoginPassword, txtRegPassword;
    private JButton btnLogin, btnGoToRegister, btnRegister, btnBackToLogin;
    private Login registeredUser;

    public LoginAndRegistration() {
        setTitle("Login & Registration");
        setSize(350, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new CardLayout());

        // ================== LOGIN PANEL ==================
        loginPanel = new JPanel();
        loginPanel.setLayout(new BoxLayout(loginPanel, BoxLayout.Y_AXIS));
        loginPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel lblLoginTitle = new JLabel("Login to QuickChat");
        lblLoginTitle.setFont(new Font("Arial", Font.BOLD, 16));
        lblLoginTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        txtLoginUsername = new JTextField(15);
        txtLoginUsername.setMaximumSize(new Dimension(200, 30));
        
        txtLoginPassword = new JPasswordField(15);
        txtLoginPassword.setMaximumSize(new Dimension(200, 30));

        btnLogin = new JButton("Login");
        btnGoToRegister = new JButton("Don't have an account? Register");

        loginPanel.add(lblLoginTitle);
        loginPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        loginPanel.add(new JLabel("Username:"));
        loginPanel.add(txtLoginUsername);
        loginPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        loginPanel.add(new JLabel("Password:"));
        loginPanel.add(txtLoginPassword);
        loginPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        loginPanel.add(btnLogin);
        loginPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        loginPanel.add(btnGoToRegister);

        // ================== REGISTER PANEL ==================
        registerPanel = new JPanel();
        registerPanel.setLayout(new BoxLayout(registerPanel, BoxLayout.Y_AXIS));
        registerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel lblRegTitle = new JLabel("Create New Account");
        lblRegTitle.setFont(new Font("Arial", Font.BOLD, 16));
        lblRegTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        txtRegFirstName = new JTextField(15);
        txtRegFirstName.setMaximumSize(new Dimension(200, 30));
        
        txtRegLastName = new JTextField(15);
        txtRegLastName.setMaximumSize(new Dimension(200, 30));
        
        txtRegUsername = new JTextField(15);
        txtRegUsername.setMaximumSize(new Dimension(200, 30));
        
        txtRegPassword = new JPasswordField(15);
        txtRegPassword.setMaximumSize(new Dimension(200, 30));
        
        txtRegCell = new JTextField(15);
        txtRegCell.setMaximumSize(new Dimension(200, 30));

        btnRegister = new JButton("Register");
        btnBackToLogin = new JButton("Back to Login");

        registerPanel.add(lblRegTitle);
        registerPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        registerPanel.add(new JLabel("First Name:"));
        registerPanel.add(txtRegFirstName);
        registerPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        registerPanel.add(new JLabel("Last Name:"));
        registerPanel.add(txtRegLastName);
        registerPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        registerPanel.add(new JLabel("Username (must contain _ and ≤5 chars):"));
        registerPanel.add(txtRegUsername);
        registerPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        registerPanel.add(new JLabel("Password (8+ chars, capital, number, special):"));
        registerPanel.add(txtRegPassword);
        registerPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        registerPanel.add(new JLabel("Cellphone (+27XXXXXXXXX):"));
        registerPanel.add(txtRegCell);
        registerPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        registerPanel.add(btnRegister);
        registerPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        registerPanel.add(btnBackToLogin);

        // ================== ACTIONS ==================
        btnLogin.addActionListener(e -> {
            if (registeredUser != null) {
                String enteredUser = txtLoginUsername.getText();
                String enteredPass = new String(txtLoginPassword.getPassword());

                String status = registeredUser.returnLoginStatus(enteredUser, enteredPass);
                JOptionPane.showMessageDialog(this, status);
                
                // If login successful, open chat application
                if (status.contains("Welcome")) {
                    openChatApplication();
                }
            } else {
                JOptionPane.showMessageDialog(this, "No user registered yet! Please register first.");
            }
        });

        btnGoToRegister.addActionListener(e -> {
            switchToPanel(registerPanel);
        });

        btnBackToLogin.addActionListener(e -> {
            switchToPanel(loginPanel);
        });

        btnRegister.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String firstName = txtRegFirstName.getText().trim();
                String lastName = txtRegLastName.getText().trim();
                String username = txtRegUsername.getText().trim();
                String password = new String(txtRegPassword.getPassword());
                String cellphone = txtRegCell.getText().trim();
                // Validate required fields
                if (firstName.isEmpty() || lastName.isEmpty() || username.isEmpty() || password.isEmpty() || cellphone.isEmpty()) {
                    JOptionPane.showMessageDialog(LoginAndRegistration.this, "Please fill in all fields!");
                    return;
                }
                registeredUser = new Login(firstName, lastName);
                String result = registeredUser.registerUser(username, password, cellphone);
                JOptionPane.showMessageDialog(LoginAndRegistration.this, result);
                if (result.contains("User registered successfully")) {
                    // Clear registration fields
                    txtRegFirstName.setText("");
                    txtRegLastName.setText("");
                    txtRegUsername.setText("");
                    txtRegPassword.setText("");
                    txtRegCell.setText("");
                    
                    switchToPanel(loginPanel);
                }
            }
        });

        // Add panels to frame
        add(loginPanel, "Login");
        add(registerPanel, "Register");

        switchToPanel(loginPanel); // Start with login
    }
    
    private void openChatApplication() {
        // Create and show the chat application
        ChatApplication chatApp = new ChatApplication(registeredUser);
        chatApp.setVisible(true);
        this.dispose(); // Close login window
    }

    private void switchToPanel(JPanel panel) {
        CardLayout cardLayout = (CardLayout) getContentPane().getLayout();
        
        if (panel == loginPanel) {
            cardLayout.show(getContentPane(), "Login");
        } else {
            cardLayout.show(getContentPane(), "Register");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new LoginAndRegistration().setVisible(true);
        });
    }
}