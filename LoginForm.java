package com.railway.gui;
import javax.swing.ImageIcon;
import com.railway.gui.Dashboard;
import java.sql.Connection;
import java.sql.PreparedStatement;
import com.railway.util.UserSession;
import java.sql.ResultSet;
import com.railway.util.DatabaseConnection;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import com.railway.gui.SignupForm;

public class LoginForm extends JFrame implements ActionListener {
    JTextField usernameField;
    JPasswordField passwordField;
    JButton loginButton;
    JButton signupButton;
    public LoginForm() {
        setTitle("Railway Reservation System - Login");
        ImageIcon icon = new ImageIcon("images/train.png");
setIconImage(
        icon.getImage());
        setSize(400, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JPanel panel = new JPanel();
        panel.setBackground(new Color(235, 243, 252));
        panel.setLayout(null);
        JLabel title = new JLabel("Login Form");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(new Color(0, 51, 153));
        title.setBounds(130, 20, 200, 30);
        panel.add(title);
        signupButton = new JButton("Create Account");
signupButton.setBounds( 100, 260, 180, 35);
signupButton.setBackground( new Color(0, 102, 204));
signupButton.setForeground( Color.WHITE);
signupButton.setFocusPainted(false);
signupButton.setFont(
new java.awt.Font(
        "Arial",
        java.awt.Font.BOLD,
        14));
signupButton.addActionListener(this);
panel.add(signupButton);
        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(50, 80, 100, 25);
        panel.add(userLabel);
        usernameField = new JTextField();
        usernameField.setBounds(150, 80, 180, 25);
        panel.add(usernameField);
        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(50, 130, 100, 25);
        panel.add(passLabel);
        passwordField = new JPasswordField();
        passwordField.setBounds(150, 130, 180, 25);
        panel.add(passwordField);
        loginButton = new JButton("Login");
        loginButton.setBounds(140, 190, 100, 35);
        loginButton.addActionListener(this);
        loginButton.setBackground(new Color(0, 102, 204));
loginButton.setForeground(Color.WHITE);
loginButton.setFocusPainted(false);
loginButton.setFont(
        new Font("Arial",
        Font.BOLD,
        16));
        panel.add(loginButton);
        add(panel);
        setVisible(true);
    }

    @Override
public void actionPerformed(
        ActionEvent e) {
    if(e.getSource() ==signupButton) {
        dispose();
        new SignupForm();
        return;
    }
    if(e.getSource() == loginButton) {
        try {
            String username = usernameField.getText();
            String password = String.valueOf(passwordField.getPassword());
            Connection conn = DatabaseConnection.getConnection();
            String sql ="SELECT * FROM users " +"WHERE username = ? " +"AND password = ?";
            PreparedStatement ps =conn.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs =ps.executeQuery();
            if(rs.next()) {
                UserSession.username = username;
                dispose();
                new Dashboard();
            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "Invalid Username or Password!");
            }
        } catch(Exception ex) {
            ex.printStackTrace();
        }
    }
}
}