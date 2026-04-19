package com.quiz;

import javax.swing.*;
import java.awt.*;

public class QuizLauncher {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("Java Quiz Application");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(640, 500);
            frame.setLocationRelativeTo(null);
            frame.setResizable(false);

            // Show Login screen first
            LoginApplet loginPanel = new LoginApplet(frame);
            loginPanel.setPreferredSize(new Dimension(640, 500));

            frame.add(loginPanel, BorderLayout.CENTER);
            frame.pack();
            frame.setVisible(true);
        });
    }
}