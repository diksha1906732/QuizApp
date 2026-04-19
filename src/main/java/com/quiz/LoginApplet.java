package com.quiz;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginApplet extends JPanel implements ActionListener {

    private static final Color BG_COLOR   = new Color(240, 244, 248);
    private static final Color CARD_COLOR = Color.WHITE;
    private static final Color PRIMARY    = new Color(37,  99, 235);
    private static final Color SUCCESS    = new Color(22, 163,  74);
    private static final Color DANGER     = new Color(220,  38,  38);
    private static final Color TEXT_MAIN  = new Color(17,  24,  39);
    private static final Color TEXT_MUTED = new Color(107, 114, 128);

    private static final int SCREEN_LOGIN    = 0;
    private static final int SCREEN_REGISTER = 1;
    private int currentScreen = SCREEN_LOGIN;

    private UserManager userManager;
    private JFrame      parentFrame;

    // ── Login components ──────────────────────────────────
    private JTextField  loginUsernameField;
    private JPasswordField loginPasswordField;
    private JButton     btnLogin;
    private JButton     btnGoRegister;
    private JLabel      lblLoginMessage;

    // ── Register components ───────────────────────────────
    private JTextField  regUsernameField;
    private JPasswordField regPasswordField;
    private JPasswordField regConfirmField;
    private JButton     btnRegister;
    private JButton     btnGoLogin;
    private JLabel      lblRegMessage;

    // ─────────────────────────────────────────────────────
    public LoginApplet(JFrame parentFrame) {
        this.parentFrame = parentFrame;
        this.userManager = new UserManager();
        setBackground(BG_COLOR);
        setLayout(new GridBagLayout());
        buildLoginScreen();
    }

    // ─────────────────────────────────────────────────────
    //  Login Screen
    // ─────────────────────────────────────────────────────
    private void buildLoginScreen() {
        removeAll();
        currentScreen = SCREEN_LOGIN;

        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(CARD_COLOR);
        card.setBorder(BorderFactory.createLineBorder(new Color(220, 225, 235), 1));
        card.setPreferredSize(new Dimension(380, 420));

        GridBagConstraints c = new GridBagConstraints();
        c.fill      = GridBagConstraints.HORIZONTAL;
        c.insets    = new Insets(8, 24, 8, 24);
        c.gridwidth = 1;
        c.weightx   = 1.0;

        // Title
        JLabel title = makeJLabel("Welcome Back!", 22, Font.BOLD, TEXT_MAIN, SwingConstants.CENTER);
        c.gridy = 0; c.insets = new Insets(28, 24, 4, 24);
        card.add(title, c);

        // Subtitle
        JLabel sub = makeJLabel("Login to start the quiz", 13, Font.PLAIN, TEXT_MUTED, SwingConstants.CENTER);
        c.gridy = 1; c.insets = new Insets(0, 24, 20, 24);
        card.add(sub, c);

        // Username label
        JLabel lblUser = makeJLabel("Username", 12, Font.BOLD, TEXT_MAIN, SwingConstants.LEFT);
        c.gridy = 2; c.insets = new Insets(6, 24, 2, 24);
        card.add(lblUser, c);

        // Username field
        loginUsernameField = makeTextField();
        c.gridy = 3; c.insets = new Insets(0, 24, 8, 24);
        card.add(loginUsernameField, c);

        // Password label
        JLabel lblPass = makeJLabel("Password", 12, Font.BOLD, TEXT_MAIN, SwingConstants.LEFT);
        c.gridy = 4; c.insets = new Insets(6, 24, 2, 24);
        card.add(lblPass, c);

        // Password field
        loginPasswordField = makePasswordField();
        c.gridy = 5; c.insets = new Insets(0, 24, 8, 24);
        card.add(loginPasswordField, c);

        // Message label
        lblLoginMessage = makeJLabel("", 12, Font.PLAIN, DANGER, SwingConstants.CENTER);
        c.gridy = 6; c.insets = new Insets(0, 24, 4, 24);
        card.add(lblLoginMessage, c);

        // Login button
        btnLogin = makeJButton("Login", PRIMARY, Color.WHITE, 14, Font.BOLD);
        btnLogin.addActionListener(this);
        c.gridy = 7; c.insets = new Insets(4, 24, 8, 24);
        card.add(btnLogin, c);

        // Divider
        JSeparator sep = new JSeparator();
        sep.setForeground(new Color(220, 225, 235));
        c.gridy = 8; c.insets = new Insets(4, 24, 4, 24);
        card.add(sep, c);

        // Go to register
        JLabel noAccount = makeJLabel("Don't have an account?", 12, Font.PLAIN, TEXT_MUTED, SwingConstants.CENTER);
        c.gridy = 9; c.insets = new Insets(4, 24, 2, 24);
        card.add(noAccount, c);

        btnGoRegister = makeJButton("Create Account", CARD_COLOR, PRIMARY, 12, Font.BOLD);
        btnGoRegister.setBorder(BorderFactory.createLineBorder(PRIMARY, 1));
        btnGoRegister.addActionListener(this);
        c.gridy = 10; c.insets = new Insets(2, 24, 20, 24);
        card.add(btnGoRegister, c);

        GridBagConstraints outer = new GridBagConstraints();
        outer.insets = new Insets(20, 20, 20, 20);
        add(card, outer);
        revalidate(); repaint();
    }

    // ─────────────────────────────────────────────────────
    //  Register Screen
    // ─────────────────────────────────────────────────────
    private void buildRegisterScreen() {
        removeAll();
        currentScreen = SCREEN_REGISTER;

        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(CARD_COLOR);
        card.setBorder(BorderFactory.createLineBorder(new Color(220, 225, 235), 1));
        card.setPreferredSize(new Dimension(380, 480));

        GridBagConstraints c = new GridBagConstraints();
        c.fill      = GridBagConstraints.HORIZONTAL;
        c.insets    = new Insets(8, 24, 8, 24);
        c.gridwidth = 1;
        c.weightx   = 1.0;

        // Title
        JLabel title = makeJLabel("Create Account", 22, Font.BOLD, TEXT_MAIN, SwingConstants.CENTER);
        c.gridy = 0; c.insets = new Insets(28, 24, 4, 24);
        card.add(title, c);

        // Subtitle
        JLabel sub = makeJLabel("Register to play the quiz", 13, Font.PLAIN, TEXT_MUTED, SwingConstants.CENTER);
        c.gridy = 1; c.insets = new Insets(0, 24, 20, 24);
        card.add(sub, c);

        // Username label
        JLabel lblUser = makeJLabel("Username", 12, Font.BOLD, TEXT_MAIN, SwingConstants.LEFT);
        c.gridy = 2; c.insets = new Insets(6, 24, 2, 24);
        card.add(lblUser, c);

        // Username field
        regUsernameField = makeTextField();
        c.gridy = 3; c.insets = new Insets(0, 24, 8, 24);
        card.add(regUsernameField, c);

        // Password label
        JLabel lblPass = makeJLabel("Password", 12, Font.BOLD, TEXT_MAIN, SwingConstants.LEFT);
        c.gridy = 4; c.insets = new Insets(6, 24, 2, 24);
        card.add(lblPass, c);

        // Password field
        regPasswordField = makePasswordField();
        c.gridy = 5; c.insets = new Insets(0, 24, 8, 24);
        card.add(regPasswordField, c);

        // Confirm password label
        JLabel lblConfirm = makeJLabel("Confirm Password", 12, Font.BOLD, TEXT_MAIN, SwingConstants.LEFT);
        c.gridy = 6; c.insets = new Insets(6, 24, 2, 24);
        card.add(lblConfirm, c);

        // Confirm password field
        regConfirmField = makePasswordField();
        c.gridy = 7; c.insets = new Insets(0, 24, 8, 24);
        card.add(regConfirmField, c);

        // Message label
        lblRegMessage = makeJLabel("", 12, Font.PLAIN, DANGER, SwingConstants.CENTER);
        c.gridy = 8; c.insets = new Insets(0, 24, 4, 24);
        card.add(lblRegMessage, c);

        // Register button
        btnRegister = makeJButton("Create Account", PRIMARY, Color.WHITE, 14, Font.BOLD);
        btnRegister.addActionListener(this);
        c.gridy = 9; c.insets = new Insets(4, 24, 8, 24);
        card.add(btnRegister, c);

        // Divider
        JSeparator sep = new JSeparator();
        sep.setForeground(new Color(220, 225, 235));
        c.gridy = 10; c.insets = new Insets(4, 24, 4, 24);
        card.add(sep, c);

        // Go to login
        JLabel haveAccount = makeJLabel("Already have an account?", 12, Font.PLAIN, TEXT_MUTED, SwingConstants.CENTER);
        c.gridy = 11; c.insets = new Insets(4, 24, 2, 24);
        card.add(haveAccount, c);

        btnGoLogin = makeJButton("Back to Login", CARD_COLOR, PRIMARY, 12, Font.BOLD);
        btnGoLogin.setBorder(BorderFactory.createLineBorder(PRIMARY, 1));
        btnGoLogin.addActionListener(this);
        c.gridy = 12; c.insets = new Insets(2, 24, 20, 24);
        card.add(btnGoLogin, c);

        GridBagConstraints outer = new GridBagConstraints();
        outer.insets = new Insets(20, 20, 20, 20);
        add(card, outer);
        revalidate(); repaint();
    }

    // ─────────────────────────────────────────────────────
    //  Events
    // ─────────────────────────────────────────────────────
    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();

        // ── Switch screens ────────────────────────────────
        if (src == btnGoRegister) { buildRegisterScreen(); return; }
        if (src == btnGoLogin)    { buildLoginScreen();    return; }

        // ── Login ─────────────────────────────────────────
        if (src == btnLogin) {
            String username = loginUsernameField.getText().trim();
            String password = new String(loginPasswordField.getPassword()).trim();

            if (username.isEmpty() || password.isEmpty()) {
                lblLoginMessage.setForeground(DANGER);
                lblLoginMessage.setText("Please fill in all fields.");
                return;
            }

            if (userManager.login(username, password)) {
                // Login success — launch quiz
                launchQuiz(username);
            } else {
                lblLoginMessage.setForeground(DANGER);
                lblLoginMessage.setText("Invalid username or password.");
            }
            return;
        }

        // ── Register ──────────────────────────────────────
        if (src == btnRegister) {
            String username = regUsernameField.getText().trim();
            String password = new String(regPasswordField.getPassword()).trim();
            String confirm  = new String(regConfirmField.getPassword()).trim();

            if (username.isEmpty() || password.isEmpty() || confirm.isEmpty()) {
                lblRegMessage.setForeground(DANGER);
                lblRegMessage.setText("Please fill in all fields.");
                return;
            }

            if (username.length() < 3) {
                lblRegMessage.setForeground(DANGER);
                lblRegMessage.setText("Username must be at least 3 characters.");
                return;
            }

            if (password.length() < 4) {
                lblRegMessage.setForeground(DANGER);
                lblRegMessage.setText("Password must be at least 4 characters.");
                return;
            }

            if (!password.equals(confirm)) {
                lblRegMessage.setForeground(DANGER);
                lblRegMessage.setText("Passwords do not match.");
                return;
            }

            if (userManager.userExists(username)) {
                lblRegMessage.setForeground(DANGER);
                lblRegMessage.setText("Username already taken. Try another.");
                return;
            }

            boolean success = userManager.register(username, password);
            if (success) {
                lblRegMessage.setForeground(SUCCESS);
                lblRegMessage.setText("Account created! You can now login.");
            } else {
                lblRegMessage.setForeground(DANGER);
                lblRegMessage.setText("Registration failed. Try again.");
            }
            return;
        }
    }

    // ─────────────────────────────────────────────────────
    //  Launch Quiz after successful login
    // ─────────────────────────────────────────────────────
    private void launchQuiz(String username) {
        parentFrame.getContentPane().removeAll();

        QuizApplet quiz = new QuizApplet(username);
        quiz.setPreferredSize(new Dimension(640, 500));
        quiz.init();

        parentFrame.add(quiz, BorderLayout.CENTER);
        parentFrame.pack();
        parentFrame.revalidate();
        parentFrame.repaint();
    }

    // ─────────────────────────────────────────────────────
    //  Helpers
    // ─────────────────────────────────────────────────────
    private JLabel makeJLabel(String text, int size, int style, Color fg, int align) {
        JLabel lbl = new JLabel(text, align);
        lbl.setFont(new Font("SansSerif", style, size));
        lbl.setForeground(fg);
        return lbl;
    }

    private JTextField makeTextField() {
        JTextField f = new JTextField();
        f.setFont(new Font("SansSerif", Font.PLAIN, 13));
        f.setPreferredSize(new Dimension(300, 36));
        f.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(209, 213, 219), 1),
                BorderFactory.createEmptyBorder(4, 10, 4, 10)
        ));
        return f;
    }

    private JPasswordField makePasswordField() {
        JPasswordField f = new JPasswordField();
        f.setFont(new Font("SansSerif", Font.PLAIN, 13));
        f.setPreferredSize(new Dimension(300, 36));
        f.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(209, 213, 219), 1),
                BorderFactory.createEmptyBorder(4, 10, 4, 10)
        ));
        return f;
    }

    private JButton makeJButton(String text, Color bg, Color fg, int size, int style) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("SansSerif", style, size));
        btn.setBackground(bg);
        btn.setForeground(fg);
        btn.setFocusPainted(false);
        btn.setPreferredSize(new Dimension(300, 38));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }
}