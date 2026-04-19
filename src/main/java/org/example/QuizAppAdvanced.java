import javax.swing.*;
import java.awt.event.*;

public class QuizAppAdvanced extends JFrame implements ActionListener {

    // Login
    JTextField username;
    JPasswordField password;
    JButton loginBtn;

    // Quiz
    JLabel question, timerLabel;
    JRadioButton r1, r2, r3, r4;
    ButtonGroup bg;
    JButton next;

    int count = 0, score = 0, time = 15;
    Timer timer;

    String questions[] = {
            "1. Java is?",
            "2. Which is not OOP concept?",
            "3. Which keyword is used for inheritance?",
            "4. Which method starts thread?",
            "5. Which package contains AWT classes?"
    };

    String options[][] = {
            {"Programming Language", "Database", "OS", "Browser"},
            {"Encapsulation", "Inheritance", "Compilation", "Polymorphism"},
            {"this", "super", "extends", "final"},
            {"run()", "start()", "init()", "main()"},
            {"java.io", "java.util", "java.awt", "java.lang"}
    };

    int answers[] = {0, 2, 2, 1, 2};

    QuizAppAdvanced() {
        setTitle("Quiz App");
        setSize(600, 400);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        showLogin();

        setVisible(true);
    }

    void showLogin() {
        getContentPane().removeAll();

        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(200, 100, 100, 30);
        add(userLabel);

        username = new JTextField();
        username.setBounds(300, 100, 120, 30);
        add(username);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(200, 140, 100, 30);
        add(passLabel);

        password = new JPasswordField();
        password.setBounds(300, 140, 120, 30);
        add(password);

        loginBtn = new JButton("Login");
        loginBtn.setBounds(250, 200, 100, 30);
        add(loginBtn);

        loginBtn.addActionListener(e -> {
            if (username.getText().equals("admin") &&
                    new String(password.getPassword()).equals("1234")) {
                showQuiz();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Login!");
            }
        });

        repaint();
    }

    void showQuiz() {
        getContentPane().removeAll();

        question = new JLabel();
        question.setBounds(50, 50, 500, 30);
        add(question);

        timerLabel = new JLabel("Time: 15");
        timerLabel.setBounds(450, 10, 100, 30);
        add(timerLabel);

        r1 = new JRadioButton();
        r2 = new JRadioButton();
        r3 = new JRadioButton();
        r4 = new JRadioButton();

        r1.setBounds(50, 100, 300, 30);
        r2.setBounds(50, 140, 300, 30);
        r3.setBounds(50, 180, 300, 30);
        r4.setBounds(50, 220, 300, 30);

        bg = new ButtonGroup();
        bg.add(r1); bg.add(r2); bg.add(r3); bg.add(r4);

        add(r1); add(r2); add(r3); add(r4);

        next = new JButton("Next");
        next.setBounds(250, 270, 100, 30);
        add(next);

        next.addActionListener(this);

        loadQuestion();
        startTimer();

        repaint();
    }

    void loadQuestion() {
        if (count < questions.length) {
            question.setText(questions[count]);

            r1.setText(options[count][0]);
            r2.setText(options[count][1]);
            r3.setText(options[count][2]);
            r4.setText(options[count][3]);

            bg.clearSelection();
            time = 15;
        }
    }

    void startTimer() {
        timer = new Timer(1000, e -> {
            time--;
            timerLabel.setText("Time: " + time);

            if (time <= 0) {
                next.doClick(); // auto next
            }
        });
        timer.start();
    }

    public void actionPerformed(ActionEvent e) {
        int ans = -1;

        if (r1.isSelected()) ans = 0;
        else if (r2.isSelected()) ans = 1;
        else if (r3.isSelected()) ans = 2;
        else if (r4.isSelected()) ans = 3;

        if (ans == answers[count]) score++;

        count++;

        if (count < questions.length) {
            loadQuestion();
        } else {
            timer.stop();
            showResult();
        }
    }

    void showResult() {
        getContentPane().removeAll();

        JLabel result = new JLabel("Final Score: " + score + "/" + questions.length);
        result.setBounds(200, 150, 200, 30);
        add(result);

        repaint();
    }

    public static void main(String[] args) {
        new QuizAppAdvanced();
    }
}
