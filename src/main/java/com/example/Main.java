package com.example;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Main {
    // SECURITY ISSUE: Hardcoded AWS credentials (will be caught by Gitleaks)
    private static final String AWS_ACCESS_KEY = "AKIAIOSFODNN7EXAMPLE";
    private static final String AWS_SECRET_KEY = "wJalrXUtnFEMI/K7MDENG/bPxRfiCYEXAMPLEKEY";

    public static void main(String[] args) {
        System.out.println("Java Security Demo");

        // SECURITY ISSUE: Command injection vulnerability (caught by SpotBugs)
        if (args.length > 0) {
            executeCommand(args[0]);
        }

        // FORMATTING ISSUE: Bad formatting (will be caught by Google Java Format)
        String[]users={"Alice","Bob","Charlie"};
        for(String user:users){
            System.out.println(user);
        }
    }

    private static void executeCommand(String cmd) {
        try {
            // SECURITY ISSUE: Command injection - executing user input directly
            // This is vulnerable to command injection attacks
            Runtime.getRuntime().exec(cmd);
            System.out.println("Executed command: " + cmd);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // SECURITY ISSUE: SQL Injection vulnerability
    public static void getUserData(String userId) {
        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost/test");
            Statement stmt = conn.createStatement();
            // SQL Injection: concatenating user input directly into query
            String query = "SELECT * FROM users WHERE id = '" + userId + "'";
            stmt.executeQuery(query);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
