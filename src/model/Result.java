package model;

import java.util.Date;

public class Result {

    private int resultId;
    private int userId;
    private int quizId;
    private int score;
    private Date date;

    public Result() {}

    public Result(int resultId, int userId, int quizId, int score, Date date) {
        this.resultId = resultId;
        this.userId = userId;
        this.quizId = quizId;
        this.score = score;
        this.date = date;
    }

    public int getResultId() {
        return resultId;
    }

    public int getUserId() {
        return userId;
    }

    public int getQuizId() {
        return quizId;
    }

    public int getScore() {
        return score;
    }

    public Date getDate() {
        return date;
    }

    public void setResultId(int resultId) {
        this.resultId = resultId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public void setQuizId(int quizId) {
        this.quizId = quizId;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public void setDate(Date date) {
        this.date = date;
    }
}