package model;

public class ExamResult {

    private int score;
    private int totalQuestions;
    private int timeTaken;

    public ExamResult(int score, int totalQuestions, int timeTaken) {
        this.score = score;
        this.totalQuestions = totalQuestions;
        this.timeTaken = timeTaken;
    }

    public int getScore() {
        return score;
    }

    public int getTotalQuestions() {
        return totalQuestions;
    }

    public int getTimeTaken() {
        return timeTaken;
    }
}
