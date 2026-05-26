package com.railway.main;

import com.railway.gui.LoginForm;
import com.railway.util.DatabaseConnection;

public class Main {
    public static void main(String[] args) {
        boolean connected = DatabaseConnection.testConnection();
        if (connected) {
            System.out.println("Database Connected Successfully!");
            new LoginForm();
        } else {
            System.out.println("Database Connection Failed!");
        }
    }
}