package com.quiz;

import java.applet.Applet;
import java.awt.*;
import java.awt.event.*;

public class QuizApplet extends Applet implements ActionListener, Runnable {

    private String loggedInUser = "Player";

    private static final int SCREEN_SUBJECT  = 0;
    private static final int SCREEN_QUESTION = 1;
    private static final int SCREEN_RESULT   = 2;
    private static final int SCREEN_REVIEW   = 3;
    private int currentScreen = SCREEN_SUBJECT;

    private Question[]   questions;
    private ScoreManager scoreManager;
    private int          currentIndex = 0;
    private String       selectedSubject = "Java";

    private static final int TIME_PER_QUESTION = 20;
    private int     timeLeft     = TIME_PER_QUESTION;
    private Thread  timerThread;
    private boolean timerRunning = false;
    private boolean answered     = false;

    // Subject screen
    private Button btnJava;
    private Button btnPython;
    private Button btnC;
    private Button btnCpp;
    private Button btnHtml;
    private Button btnCss;
    private Button btnJavaScript;

    // Question screen
    private Label    lblQuestion;
    private Label    lblTimer;
    private Label    lblScore;
    private Label    lblProgress;
    private Button[] btnOptions = new Button[4];
    private Button   btnNext;
    private Panel    optionPanel;

    // Result screen
    private Button btnReview;
    private Button btnRestart;

    // Review screen
    private Button btnBack;
    private List   reviewList;

    private static final Color BG_COLOR    = new Color(240, 244, 248);
    private static final Color CARD_COLOR  = Color.WHITE;
    private static final Color PRIMARY     = new Color(37,  99, 235);
    private static final Color SUCCESS     = new Color(22, 163,  74);
    private static final Color DANGER      = new Color(220,  38,  38);
    private static final Color WARNING     = new Color(217, 119,   6);
    private static final Color TEXT_MAIN   = new Color(17,  24,  39);
    private static final Color TEXT_MUTED  = new Color(107, 114, 128);

    // Subject button colors
    private static final Color CLR_JAVA   = new Color(237, 107,  28);
    private static final Color CLR_PYTHON = new Color( 53, 114, 165);
    private static final Color CLR_C      = new Color( 90,  90, 200);
    private static final Color CLR_CPP    = new Color( 0,  126, 178);
    private static final Color CLR_HTML   = new Color(228,  77,  38);
    private static final Color CLR_CSS    = new Color( 38, 137, 228);
    private static final Color CLR_JS     = new Color(240, 180,   0);

    // ─────────────────────────────────────────────────────

    public QuizApplet() {}

    public QuizApplet(String username) {
        this.loggedInUser = username;
    }

    @Override
    public void init() {
        setBackground(BG_COLOR);
        buildSubjectScreen();
    }

    @Override
    public void destroy() {
        stopTimer();
    }

    // ── Subject Selection Screen ──────────────────────────
    private void buildSubjectScreen() {
        removeAll();
        currentScreen = SCREEN_SUBJECT;
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        Panel card = new Panel(new GridBagLayout());
        card.setBackground(CARD_COLOR);
        card.setPreferredSize(new Dimension(520, 380));

        GridBagConstraints c = new GridBagConstraints();
        c.fill    = GridBagConstraints.HORIZONTAL;
        c.weightx = 1.0;
        c.insets  = new Insets(6, 20, 6, 20);

        // Title
        Label lblTitle = makeLabel("Welcome, " + loggedInUser + "!", 22, Font.BOLD, TEXT_MAIN, Label.CENTER);
        c.gridy = 0; c.gridwidth = 2; c.insets = new Insets(20, 20, 4, 20);
        card.add(lblTitle, c);

        // Subtitle
        Label lblSub = makeLabel("Select a subject to start the quiz", 13, Font.PLAIN, TEXT_MUTED, Label.CENTER);
        c.gridy = 1; c.insets = new Insets(0, 20, 16, 20);
        card.add(lblSub, c);

        // Subject buttons — row 1
        Panel row1 = new Panel(new GridLayout(1, 4, 10, 0));
        row1.setBackground(CARD_COLOR);
        btnJava   = makeSubjectButton("Java",   CLR_JAVA);
        btnPython = makeSubjectButton("Python", CLR_PYTHON);
        btnC      = makeSubjectButton("C",      CLR_C);
        btnCpp    = makeSubjectButton("C++",    CLR_CPP);
        row1.add(btnJava);
        row1.add(btnPython);
        row1.add(btnC);
        row1.add(btnCpp);

        c.gridy = 2; c.insets = new Insets(6, 20, 6, 20);
        card.add(row1, c);

        // Subject buttons — row 2
        Panel row2 = new Panel(new GridLayout(1, 3, 10, 0));
        row2.setBackground(CARD_COLOR);
        btnHtml       = makeSubjectButton("HTML",       CLR_HTML);
        btnCss        = makeSubjectButton("CSS",        CLR_CSS);
        btnJavaScript = makeSubjectButton("JavaScript", CLR_JS);
        row2.add(btnHtml);
        row2.add(btnCss);
        row2.add(btnJavaScript);

        c.gridy = 3; c.insets = new Insets(6, 20, 6, 20);
        card.add(row2, c);

        // Info label
        Label lblInfo = makeLabel("10 questions  |  20 seconds each  |  Instant feedback",
                11, Font.ITALIC, TEXT_MUTED, Label.CENTER);
        c.gridy = 4; c.insets = new Insets(16, 20, 20, 20);
        card.add(lblInfo, c);

        gbc.insets = new Insets(20, 20, 20, 20);
        add(card, gbc);
        validate(); repaint();
    }

    // ── Question Screen ───────────────────────────────────
    private void buildQuestionScreen() {
        removeAll();
        currentScreen = SCREEN_QUESTION;
        setLayout(new BorderLayout(8, 8));

        Question q = questions[currentIndex];

        Panel topBar = new Panel(new GridLayout(1, 3, 10, 0));
        topBar.setBackground(BG_COLOR);
        lblScore    = makeLabel("Score: " + scoreManager.getScore() + "/" + questions.length,
                12, Font.BOLD, TEXT_MUTED, Label.LEFT);
        lblProgress = makeLabel(selectedSubject + "  |  Q" + (currentIndex + 1) + " of " + questions.length,
                13, Font.BOLD, TEXT_MAIN, Label.CENTER);
        lblTimer    = makeLabel(TIME_PER_QUESTION + "s",
                13, Font.BOLD, PRIMARY, Label.RIGHT);
        topBar.add(lblScore); topBar.add(lblProgress); topBar.add(lblTimer);
        add(topBar, BorderLayout.NORTH);

        Panel qCard = new Panel(new FlowLayout(FlowLayout.CENTER, 20, 18));
        qCard.setBackground(CARD_COLOR);
        lblQuestion = new Label(q.getQuestionText(), Label.CENTER);
        lblQuestion.setFont(new Font("SansSerif", Font.PLAIN, 15));
        lblQuestion.setForeground(TEXT_MAIN);
        qCard.add(lblQuestion);
        add(qCard, BorderLayout.CENTER);

        optionPanel = new Panel(new GridLayout(4, 1, 4, 8));
        optionPanel.setBackground(BG_COLOR);
        String[] opts    = q.getOptions();
        char[]   letters = {'A', 'B', 'C', 'D'};
        for (int i = 0; i < 4; i++) {
            btnOptions[i] = new Button("  " + letters[i] + ".  " + opts[i]);
            styleButton(btnOptions[i], CARD_COLOR, TEXT_MAIN, 13, Font.PLAIN);
            btnOptions[i].addActionListener(this);
            optionPanel.add(btnOptions[i]);
        }

        btnNext = new Button("  Next →  ");
        styleButton(btnNext, PRIMARY, Color.WHITE, 13, Font.BOLD);
        btnNext.setEnabled(false);
        btnNext.addActionListener(this);

        Panel navRow = new Panel(new FlowLayout(FlowLayout.RIGHT, 8, 4));
        navRow.setBackground(BG_COLOR);
        navRow.add(btnNext);

        Panel south = new Panel(new BorderLayout(6, 6));
        south.setBackground(BG_COLOR);
        south.add(optionPanel, BorderLayout.CENTER);
        south.add(navRow,      BorderLayout.SOUTH);
        add(south, BorderLayout.SOUTH);

        validate(); repaint();
        startTimer();
    }

    // ── Result Screen ─────────────────────────────────────
    private void buildResultScreen() {
        removeAll();
        currentScreen = SCREEN_RESULT;
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        Panel card = new Panel(new GridLayout(8, 1, 0, 8));
        card.setBackground(CARD_COLOR);
        card.setPreferredSize(new Dimension(480, 380));

        double pct      = scoreManager.getPercentage();
        Color  pctColor = pct >= 70 ? SUCCESS : (pct >= 50 ? WARNING : DANGER);

        Label lblTitle   = makeLabel("Quiz Complete!",    22, Font.BOLD,  TEXT_MAIN,  Label.CENTER);
        Label lblSubject = makeLabel("Subject: " + selectedSubject,
                13, Font.BOLD,  PRIMARY,    Label.CENTER);
        Label lblSc      = makeLabel(scoreManager.getScore() + " / " + scoreManager.getTotal() + " correct",
                16, Font.BOLD,  PRIMARY,    Label.CENTER);
        Label lblPct     = makeLabel(String.format("%.0f%%", pct),
                36, Font.BOLD,  pctColor,   Label.CENTER);
        Label lblGrade   = makeLabel("Grade: " + scoreManager.getGrade(),
                16, Font.BOLD,  TEXT_MUTED, Label.CENTER);
        Label lblRemark  = makeLabel(scoreManager.getRemark(),
                13, Font.ITALIC, TEXT_MUTED, Label.CENTER);

        Panel btns = new Panel(new FlowLayout(FlowLayout.CENTER, 12, 4));
        btns.setBackground(CARD_COLOR);
        btnReview  = new Button("  Review Answers  ");
        btnRestart = new Button("  Change Subject  ");
        styleButton(btnReview,  PRIMARY,    Color.WHITE, 13, Font.BOLD);
        styleButton(btnRestart, CARD_COLOR, TEXT_MAIN,   13, Font.PLAIN);
        btnReview.addActionListener(this);
        btnRestart.addActionListener(this);
        btns.add(btnReview); btns.add(btnRestart);

        Label lblTip = makeLabel("Click Review Answers to see correct answers.",
                11, Font.ITALIC, TEXT_MUTED, Label.CENTER);

        card.add(lblTitle);  card.add(lblSubject); card.add(lblSc);
        card.add(lblPct);    card.add(lblGrade);   card.add(lblRemark);
        card.add(btns);      card.add(lblTip);

        gbc.insets = new Insets(20, 40, 20, 40);
        add(card, gbc);
        validate(); repaint();
    }

    // ── Review Screen ─────────────────────────────────────
    private void buildReviewScreen() {
        removeAll();
        currentScreen = SCREEN_REVIEW;
        setLayout(new BorderLayout(6, 6));

        Label title = makeLabel("  Review — " + selectedSubject, 16, Font.BOLD, TEXT_MAIN, Label.LEFT);
        title.setBackground(CARD_COLOR);
        add(title, BorderLayout.NORTH);

        reviewList = new List(10, false);
        reviewList.setFont(new Font("Monospaced", Font.PLAIN, 12));
        reviewList.setBackground(Color.WHITE);

        for (int i = 0; i < questions.length; i++) {
            Question q      = questions[i];
            String   status = q.isCorrect() ? "[CORRECT]" : "[WRONG]  ";
            String   your   = q.isAnswered()
                    ? q.getOptions()[q.getSelectedIndex()]
                    : "Time out";
            String   correct = q.getCorrectAnswer();

            reviewList.add(status + "  Q" + (i + 1) + ": " + q.getQuestionText());
            if (!q.isCorrect()) {
                reviewList.add("         Your answer : " + your);
                reviewList.add("         Correct     : " + correct);
            }
            reviewList.add("");
        }

        add(reviewList, BorderLayout.CENTER);

        btnBack = new Button("  Back to Results  ");
        styleButton(btnBack, PRIMARY, Color.WHITE, 13, Font.BOLD);
        btnBack.addActionListener(this);

        Panel nav = new Panel(new FlowLayout(FlowLayout.LEFT, 8, 6));
        nav.setBackground(BG_COLOR);
        nav.add(btnBack);
        add(nav, BorderLayout.SOUTH);

        validate(); repaint();
    }

    // ── Timer ─────────────────────────────────────────────
    private void startTimer() {
        timeLeft     = TIME_PER_QUESTION;
        answered     = false;
        timerRunning = true;
        timerThread  = new Thread(this);
        timerThread.setDaemon(true);
        timerThread.start();
    }

    private void stopTimer() {
        timerRunning = false;
        if (timerThread != null) timerThread.interrupt();
    }

    @Override
    public void run() {
        while (timerRunning && timeLeft > 0) {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                return;
            }
            timeLeft--;
            updateTimerLabel();
        }
        if (timerRunning && !answered) {
            answered = true;
            disableOptions();
            if (btnNext != null) btnNext.setEnabled(true);
        }
    }

    private void updateTimerLabel() {
        if (lblTimer == null) return;
        lblTimer.setText(timeLeft + "s");
        if      (timeLeft <= 5)  lblTimer.setForeground(DANGER);
        else if (timeLeft <= 10) lblTimer.setForeground(WARNING);
        else                     lblTimer.setForeground(PRIMARY);
    }

    // ── Events ────────────────────────────────────────────
    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();

        // Subject buttons
        if (src == btnJava)       { startQuiz("Java");       return; }
        if (src == btnPython)     { startQuiz("Python");     return; }
        if (src == btnC)          { startQuiz("C");          return; }
        if (src == btnCpp)        { startQuiz("C++");        return; }
        if (src == btnHtml)       { startQuiz("HTML");       return; }
        if (src == btnCss)        { startQuiz("CSS");        return; }
        if (src == btnJavaScript) { startQuiz("JavaScript"); return; }

        if (src == btnNext) {
            stopTimer();
            currentIndex++;
            if (currentIndex < questions.length) {
                buildQuestionScreen();
            } else {
                buildResultScreen();
            }
            return;
        }

        if (src == btnReview)  { buildReviewScreen();  return; }
        if (src == btnBack)    { buildResultScreen();  return; }

        // "Change Subject" goes back to subject screen
        if (src == btnRestart) { buildSubjectScreen(); return; }

        // Option buttons
        for (int i = 0; i < 4; i++) {
            if (src == btnOptions[i] && !answered) {
                answered = true;
                questions[currentIndex].setSelectedIndex(i);

                if (questions[currentIndex].isCorrect()) {
                    scoreManager.addPoint();
                    highlight(btnOptions[i], SUCCESS);
                } else {
                    highlight(btnOptions[i], DANGER);
                    highlight(btnOptions[questions[currentIndex].getCorrectIndex()], SUCCESS);
                }

                disableOptions();
                refreshScore();
                btnNext.setEnabled(true);
                break;
            }
        }
    }

    // ── Start quiz for selected subject ───────────────────
    private void startQuiz(String subject) {
        selectedSubject = subject;
        questions       = QuestionBank.getQuestions(subject);
        scoreManager    = new ScoreManager(questions.length);
        currentIndex    = 0;
        buildQuestionScreen();
    }

    // ── Helpers ───────────────────────────────────────────
    private Button makeSubjectButton(String label, Color bg) {
        Button btn = new Button(label);
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("SansSerif", Font.BOLD, 13));
        btn.addActionListener(this);
        return btn;
    }

    private void highlight(Button btn, Color bg) {
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
    }

    private void disableOptions() {
        for (Button b : btnOptions) {
            if (b != null) b.setEnabled(false);
        }
    }

    private void refreshScore() {
        if (lblScore != null)
            lblScore.setText("Score: " + scoreManager.getScore() + "/" + questions.length);
    }

    private Label makeLabel(String text, int size, int style, Color fg, int align) {
        Label lbl = new Label(text, align);
        lbl.setFont(new Font("SansSerif", style, size));
        lbl.setForeground(fg);
        return lbl;
    }

    private void styleButton(Button btn, Color bg, Color fg, int size, int style) {
        btn.setBackground(bg);
        btn.setForeground(fg);
        btn.setFont(new Font("SansSerif", style, size));
    }
}