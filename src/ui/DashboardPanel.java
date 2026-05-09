package ui;

import service.QuizService;
import model.Quiz;
import util.Session;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class DashboardPanel extends JPanel {

    public DashboardPanel(MainFrame frame) {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Top bar: welcome + logout
        JPanel topBar = new JPanel(new BorderLayout());
        JLabel welcome = new JLabel("Welcome, " + Session.getUser().getUsername() + "!");
        welcome.setFont(new Font("SansSerif", Font.BOLD, 18));
        topBar.add(welcome, BorderLayout.WEST);

        JButton logoutBtn = new JButton("Logout");
        logoutBtn.setFont(new Font("SansSerif", Font.PLAIN, 12));
        topBar.add(logoutBtn, BorderLayout.EAST);
        add(topBar, BorderLayout.NORTH);

        // Quiz list — use JList<Quiz> with custom renderer
        QuizService service = new QuizService();
        List<Quiz> quizzes = service.getQuizzes();

        DefaultListModel<Quiz> listModel = new DefaultListModel<>();
        for (Quiz q : quizzes) {
            listModel.addElement(q);
        }

        JList<Quiz> quizList = new JList<>(listModel);
        quizList.setFont(new Font("SansSerif", Font.PLAIN, 14));
        quizList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        quizList.setCellRenderer(new QuizListRenderer());

        JScrollPane scrollPane = new JScrollPane(quizList);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Available Quizzes"));
        add(scrollPane, BorderLayout.CENTER);

        // Bottom buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 5));

        JButton startBtn = new JButton("Start Quiz");
        JButton historyBtn = new JButton("View History");

        startBtn.setFont(new Font("SansSerif", Font.BOLD, 14));
        historyBtn.setFont(new Font("SansSerif", Font.PLAIN, 14));

        buttonPanel.add(startBtn);
        buttonPanel.add(historyBtn);
        add(buttonPanel, BorderLayout.SOUTH);

        // Start quiz action
        startBtn.addActionListener(e -> {
            Quiz selected = quizList.getSelectedValue();
            if (selected != null) {
                frame.setPanel(new QuizPanel(frame, selected.getQuizId()));
            } else {
                JOptionPane.showMessageDialog(frame,
                        "Please select a quiz first.",
                        "No Quiz Selected", JOptionPane.WARNING_MESSAGE);
            }
        });

        // View history action
        historyBtn.addActionListener(e -> {
            frame.setPanel(new HistoryPanel(frame));
        });

        // Logout action
        logoutBtn.addActionListener(e -> {
            Session.logout();
            frame.setPanel(new LoginPanel(frame));
        });
    }

    /**
     * Custom renderer for JList<Quiz> — avoids fragile string parsing.
     */
    private static class QuizListRenderer extends DefaultListCellRenderer {
        @Override
        public Component getListCellRendererComponent(JList<?> list, Object value,
                int index, boolean isSelected, boolean cellHasFocus) {

            super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);

            if (value instanceof Quiz) {
                Quiz q = (Quiz) value;
                setText(q.getTitle() + "  [" + q.getDifficulty() + "]");
            }

            return this;
        }
    }
}