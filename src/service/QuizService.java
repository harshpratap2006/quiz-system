package service;

import dao.QuestionDAO;
import dao.QuizDAO;
import model.Question;
import model.Quiz;

import java.util.*;

public class QuizService {

    private QuizDAO quizDAO = new QuizDAO();
    private QuestionDAO questionDAO = new QuestionDAO();

    public List<Quiz> getQuizzes() {
        return quizDAO.getAllQuizzes();
    }

    public List<Question> getQuestions(int quizId) {
        List<Question> q = questionDAO.getQuestionsByQuiz(quizId);
        Collections.shuffle(q); // randomization
        return q;
    }

    // ---- Admin CRUD operations ----

    public boolean addQuiz(Quiz quiz) {
        return quizDAO.addQuiz(quiz);
    }

    public boolean updateQuiz(Quiz quiz) {
        return quizDAO.updateQuiz(quiz);
    }

    public boolean deleteQuiz(int quizId) {
        // Delete questions first (cascade), then the quiz
        questionDAO.deleteQuestionsByQuiz(quizId);
        return quizDAO.deleteQuiz(quizId);
    }

    public boolean addQuestion(Question question) {
        return questionDAO.addQuestion(question);
    }

    public boolean deleteQuestionsByQuiz(int quizId) {
        return questionDAO.deleteQuestionsByQuiz(quizId);
    }
}