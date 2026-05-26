package com.railway.gui;

import com.railway.util.DatabaseConnection;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class SignupForm extends JFrame implements ActionListener {

    JTextField fullNameField;
    JTextField usernameField;
    JTextField emailField;
    JTextField phoneField;
    JPasswordField passwordField;
    JPasswordField confirmField;
    JButton signupButton;
    JButton backButton;
    public SignupForm() {
        setTitle("Create Account");
        setSize(550, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(230, 242, 255));
        add(panel);
        JLabel title = new JLabel(" Create New Account");
        title.setBounds(90, 20, 400, 40);
        title.setFont(new java.awt.Font( "Verdana", java.awt.Font.BOLD, 26));
        title.setForeground(
                new Color(0, 51, 153));
        panel.add(title);
        JLabel nameLabel = new JLabel( "Full Name");
        nameLabel.setBounds( 70, 90, 120, 30);
        panel.add(nameLabel);
        fullNameField = new JTextField();
        fullNameField.setBounds( 220, 90, 220, 30);
        panel.add(fullNameField);
        JLabel userLabel = new JLabel( "Username");
        userLabel.setBounds( 70, 140, 120, 30);
        panel.add(userLabel);
        usernameField = new JTextField();
        usernameField.setBounds( 220, 140, 220, 30);
        panel.add(usernameField);
        JLabel emailLabel = new JLabel( "Email");
        emailLabel.setBounds( 70, 190, 120, 30);
        panel.add(emailLabel);
        emailField = new JTextField();
        emailField.setBounds( 220, 190, 220, 30);
        panel.add(emailField);
        JLabel phoneLabel = new JLabel("Phone");
        phoneLabel.setBounds(70, 240, 120, 30);
        panel.add(phoneLabel);
        phoneField = new JTextField();
        phoneField.setBounds(220, 240, 220, 30);
        panel.add(phoneField);
        JLabel passLabel = new JLabel( "Password");
        passLabel.setBounds( 70, 290, 120, 30);
        panel.add(passLabel);
        passwordField = new JPasswordField();
        passwordField.setBounds( 220, 290, 220, 30);
        panel.add(passwordField);
        JLabel confirmLabel = new JLabel("Confirm Password");
        confirmLabel.setBounds(70, 340, 140, 30);
        panel.add(confirmLabel);
        confirmField = new JPasswordField();
        confirmField.setBounds( 220, 340, 220, 30);
        panel.add(confirmField);
        signupButton = new JButton( "Create Account");
        signupButton.setBounds( 170, 430, 180, 40);
        signupButton.setBackground(
                new Color(0, 102, 204));
        signupButton.setForeground(Color.WHITE);
        signupButton.setFocusPainted(false);
        signupButton.setFont(
                new java.awt.Font(
                        "Arial",
                        java.awt.Font.BOLD,
                        15));
        signupButton.addActionListener(this);
        panel.add(signupButton);
        backButton = new JButton("Back");
        backButton.setBounds(170, 490, 180, 35);
        backButton.setBackground(Color.DARK_GRAY);
        backButton.setForeground( Color.WHITE);
        backButton.addActionListener( this);
        panel.add(backButton);
        setVisible(true);
    }

    @Override
    public void actionPerformed(
            ActionEvent e) {
        if(e.getSource() == signupButton) {
    dispose();
    new SignupForm();
}
        if(e.getSource() == backButton) {
            dispose();
            new LoginForm();
        }
        if(e.getSource() == signupButton) {
            try {
                String fullName = fullNameField.getText();
                String username = usernameField.getText();
                String email = emailField.getText();
                String phone = phoneField.getText();
                String password = String.valueOf(passwordField.getPassword());
                String confirm =String.valueOf(confirmField.getPassword());
                if(fullName.isEmpty()|| username.isEmpty()|| email.isEmpty()|| phone.isEmpty()|| password.isEmpty()) {
                    JOptionPane.showMessageDialog(
                            this,
                            "Please fill all fields!");
                    return;
                }
                if(!password.equals(confirm)) {
                    JOptionPane.showMessageDialog(
                            this,
                            "Passwords do not match!");
                    return;
                }
                Connection conn =DatabaseConnection.getConnection();
                String sql ="INSERT INTO users " + "(username, password, " + "full_name, email, phone) " +
                "VALUES (?, ?, ?, ?, ?)";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setString(1, username);
                ps.setString(2, password);
                ps.setString(3, fullName);
                ps.setString(4, email);
                ps.setString(5, phone);
                ps.executeUpdate();
                JOptionPane.showMessageDialog(
                        this,
                        "Account Created Successfully!");
                dispose();
                new LoginForm();
            } catch(Exception ex) {
                JOptionPane.showMessageDialog(
                        this,
                        "Username or Email already exists!");
                ex.printStackTrace();
            }
        }
    }
}