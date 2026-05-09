package ui;

import model.Question;
import model.Result;
import service.QuizService;
import service.ResultService;
import util.Session;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class QuizPanel extends JPanel {

    private final List<Question> questions;
    private final QuizService quizService = new QuizService();
    private final ResultService resultService = new ResultService();

    private int index = 0;
    private int score = 0;
    private final int quizId;

    private JLabel questionLabel;
    private JLabel infoLabel;        // "Question X of Y"
    private JLabel timerLabel;
    private JRadioButton[] options;
    private ButtonGroup group;
    private JButton nextBtn;

    private Timer timer;
    private int timeLeft;
    private static final int SECONDS_PER_QUESTION = 30;

    public QuizPanel(MainFrame frame, int quizId) {
        this.quizId = quizId;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        questions = quizService.getQuestions(quizId);

        if (questions.isEmpty()) {
            add(new JLabel("No questions found for this quiz.", JLabel.CENTER), BorderLayout.CENTER);
            JButton back = new JButton("Back");
            back.addActionListener(e -> frame.setPanel(new DashboardPanel(frame)));
            add(back, BorderLayout.SOUTH);
            return;
        }

        // Top panel: question info + timer
        JPanel topPanel = new JPanel(new BorderLayout());

        infoLabel = new JLabel();
        infoLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        topPanel.add(infoLabel, BorderLayout.WEST);

        timerLabel = new JLabel();
        timerLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        timerLabel.setForeground(new Color(200, 50, 50));
        topPanel.add(timerLabel, BorderLayout.EAST);

        // Question text
        questionLabel = new JLabel();
        questionLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        questionLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.add(topPanel, BorderLayout.NORTH);
        headerPanel.add(questionLabel, BorderLayout.CENTER);
        add(headerPanel, BorderLayout.NORTH);

        // Options panel
        JPanel center = new JPanel(new GridLayout(4, 1, 5, 5));
        center.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        options = new JRadioButton[4];
        group = new ButtonGroup();

        for (int i = 0; i < 4; i++) {
            options[i] = new JRadioButton();
            options[i].setFont(new Font("SansSerif", Font.PLAIN, 14));
            group.add(options[i]);
            center.add(options[i]);
        }

        add(center, BorderLayout.CENTER);

        // Next button
        nextBtn = new JButton("Next");
        nextBtn.setFont(new Font("SansSerif", Font.BOLD, 14));
        add(nextBtn, BorderLayout.SOUTH);

        loadQuestion();

        nextBtn.addActionListener(e -> {
            stopTimer();
            checkAnswer();

            index++;
            if (index < questions.size()) {
                loadQuestion();
            } else {
                submitQuiz(frame);
            }
        });
    }

    private void loadQuestion() {
        Question q = questions.get(index);
        questionLabel.setText("<html>" + q.getQuestionText() + "</html>");
        infoLabel.setText("Question " + (index + 1) + " of " + questions.size());
        group.clearSelection();

        for (int i = 0; i < 4; i++) {
            options[i].setText(q.getOptions()[i]);
        }

        // Update button text for last question
        if (index == questions.size() - 1) {
            nextBtn.setText("Submit Quiz");
        } else {
            nextBtn.setText("Next");
        }

        startTimer();
    }

    private void checkAnswer() {
        Question q = questions.get(index);

        for (int i = 0; i < 4; i++) {
            if (options[i].isSelected() && i + 1 == q.getCorrectOption()) {
                score++;
            }
        }
    }

    private void startTimer() {
        timeLeft = SECONDS_PER_QUESTION;
        updateTimerDisplay();

        timer = new Timer(1000, e -> {
            timeLeft--;
            updateTimerDisplay();

            if (timeLeft <= 0) {
                stopTimer();
                // Auto-advance on timeout
                checkAnswer();
                index++;
                if (index < questions.size()) {
                    loadQuestion();
                } else {
                    submitQuiz((MainFrame) SwingUtilities.getWindowAncestor(this));
                }
            }
        });
        timer.start();
    }

    private void stopTimer() {
        if (timer != null && timer.isRunning()) {
            timer.stop();
        }
    }

    private void updateTimerDisplay() {
        timerLabel.setText("Time: " + timeLeft + "s");
        if (timeLeft <= 10) {
            timerLabel.setForeground(Color.RED);
        } else {
            timerLabel.setForeground(new Color(200, 50, 50));
        }
    }

    private void submitQuiz(MainFrame frame) {
        stopTimer();

        int confirm = JOptionPane.showConfirmDialog(frame,
                "You scored " + score + " out of " + questions.size() + ".\nSubmit your result?",
                "Quiz Complete", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            resultService.save(new Result(0,
                    Session.getUser().getUserId(),
                    quizId,
                    score,
                    new java.util.Date()));
        }

        frame.setPanel(new ResultPanel(frame, score, questions.size()));
    }
}