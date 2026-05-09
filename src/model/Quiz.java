package model;

public class Quiz {
    private int quizId;
    private String title;
    private String difficulty;

    public Quiz() {}

    public Quiz(int quizId, String title, String difficulty) {
        this.quizId = quizId;
        this.title = title;
        this.difficulty = difficulty;
    }

    public int getQuizId() {
        return quizId;
    }

    public void setQuizId(int quizId) {
        this.quizId = quizId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }
}