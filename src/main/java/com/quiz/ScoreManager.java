package com.quiz;

public class ScoreManager {

    private int score = 0;
    private int total;

    public ScoreManager(int total) {
        this.total = total;
    }

    public void addPoint() { score++; }

    public void reset() { score = 0; }

    public int getScore()  { return score; }
    public int getTotal()  { return total; }

    public double getPercentage() {
        if (total == 0) return 0;
        return (score * 100.0) / total;
    }

    public String getGrade() {
        double pct = getPercentage();
        if (pct >= 90) return "A+";
        if (pct >= 80) return "A";
        if (pct >= 70) return "B";
        if (pct >= 60) return "C";
        if (pct >= 50) return "D";
        return "F";
    }

    public String getRemark() {
        double pct = getPercentage();
        if (pct >= 90) return "Outstanding! You aced it!";
        if (pct >= 80) return "Great work! Well done.";
        if (pct >= 70) return "Good job! Keep it up.";
        if (pct >= 60) return "Fair effort. Practice more.";
        if (pct >= 50) return "You passed. Keep studying.";
        return "Better luck next time. Don't give up!";
    }

    public String getSummary() {
        return String.format("Score: %d/%d  |  %.0f%%  |  Grade: %s",
                score, total, getPercentage(), getGrade());
    }
}
