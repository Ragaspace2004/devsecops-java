package com.example;

import java.io.BufferedReader;
import java.io.InputStreamReader;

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
            ProcessBuilder pb = new ProcessBuilder("sh", "-c", cmd);
            Process process = pb.start();
            process.waitFor();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
