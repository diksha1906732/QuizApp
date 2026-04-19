package com.quiz;

import java.io.*;
import java.util.*;

public class UserManager {

    private static final String FILE_NAME = "users.txt";
    private Map<String, String> users = new HashMap<>();

    public UserManager() {
        loadUsers();
    }

    // ── Save a new user to file ───────────────────────────
    public boolean register(String username, String password) {
        if (username.isEmpty() || password.isEmpty()) {
            return false;
        }
        if (users.containsKey(username)) {
            return false; // username already exists
        }
        users.put(username, password);
        saveUsers();
        return true;
    }

    // ── Check username and password ───────────────────────
    public boolean login(String username, String password) {
        if (!users.containsKey(username)) {
            return false; // user not found
        }
        return users.get(username).equals(password);
    }

    // ── Check if username already taken ───────────────────
    public boolean userExists(String username) {
        return users.containsKey(username);
    }

    // ── Load all users from users.txt ─────────────────────
    private void loadUsers() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(":");
                if (parts.length == 2) {
                    users.put(parts[0].trim(), parts[1].trim());
                }
            }
        } catch (IOException e) {
            System.out.println("Could not load users: " + e.getMessage());
        }
    }

    // ── Save all users to users.txt ───────────────────────
    private void saveUsers() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Map.Entry<String, String> entry : users.entrySet()) {
                writer.write(entry.getKey() + ":" + entry.getValue());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Could not save users: " + e.getMessage());
        }
    }
}