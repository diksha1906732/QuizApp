package com.quiz;

public class Question {

    private String   questionText;
    private String[] options;
    private int      correctIndex;
    private int      selectedIndex = -1;

    public Question(String questionText, String[] options, int correctIndex) {
        this.questionText = questionText;
        this.options      = options;
        this.correctIndex = correctIndex;
    }

    public String   getQuestionText() { return questionText; }
    public String[] getOptions()      { return options; }
    public int      getCorrectIndex() { return correctIndex; }
    public int      getSelectedIndex(){ return selectedIndex; }

    public void setSelectedIndex(int index) {
        this.selectedIndex = index;
    }

    public void reset() {
        this.selectedIndex = -1;
    }

    public boolean isAnswered() {
        return selectedIndex != -1;
    }

    public boolean isCorrect() {
        return isAnswered() && selectedIndex == correctIndex;
    }

    public String getCorrectAnswer() {
        return options[correctIndex];
    }

    public String getSelectedAnswer() {
        return isAnswered() ? options[selectedIndex] : "Not answered";
    }
}
