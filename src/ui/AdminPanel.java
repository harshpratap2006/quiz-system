package ui;

import model.Question;
import model.Quiz;
import service.QuizService;
import util.Session;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class AdminPanel extends JPanel {

    private final QuizService quizService = new QuizService();
    private final MainFrame frame;
    private JTable quizTable;
    private DefaultTableModel tableModel;

    public AdminPanel(MainFrame frame) {
        this.frame = frame;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Top bar
        JPanel topBar = new JPanel(new BorderLayout());
        JLabel title = new JLabel("Admin Panel — Manage Quizzes");
        title.setFont(new Font("SansSerif", Font.BOLD, 20));
        topBar.add(title, BorderLayout.WEST);

        JButton logoutBtn = new JButton("Logout");
        logoutBtn.setFont(new Font("SansSerif", Font.PLAIN, 12));
        logoutBtn.addActionListener(e -> {
            Session.logout();
            frame.setPanel(new LoginPanel(frame));
        });
        topBar.add(logoutBtn, BorderLayout.EAST);
        add(topBar, BorderLayout.NORTH);

        // Quiz table
        String[] columns = {"Quiz ID", "Title", "Difficulty"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        quizTable = new JTable(tableModel);
        quizTable.setFont(new Font("SansSerif", Font.PLAIN, 13));
        quizTable.setRowHeight(25);
        quizTable.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 13));
        quizTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scrollPane = new JScrollPane(quizTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder("All Quizzes"));
        add(scrollPane, BorderLayout.CENTER);

        // Bottom buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 5));

        JButton addQuizBtn = new JButton("Add Quiz");
        JButton deleteQuizBtn = new JButton("Delete Quiz");
        JButton addQuestionBtn = new JButton("Add Question");
        JButton refreshBtn = new JButton("Refresh");

        addQuizBtn.setFont(new Font("SansSerif", Font.BOLD, 13));
        deleteQuizBtn.setFont(new Font("SansSerif", Font.PLAIN, 13));
        addQuestionBtn.setFont(new Font("SansSerif", Font.PLAIN, 13));
        refreshBtn.setFont(new Font("SansSerif", Font.PLAIN, 13));

        buttonPanel.add(addQuizBtn);
        buttonPanel.add(deleteQuizBtn);
        buttonPanel.add(addQuestionBtn);
        buttonPanel.add(refreshBtn);
        add(buttonPanel, BorderLayout.SOUTH);

        // Load data
        refreshTable();

        // --- Action listeners ---

        addQuizBtn.addActionListener(e -> showAddQuizDialog());
        deleteQuizBtn.addActionListener(e -> deleteSelectedQuiz());
        addQuestionBtn.addActionListener(e -> showAddQuestionDialog());
        refreshBtn.addActionListener(e -> refreshTable());
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        try {
            List<Quiz> quizzes = quizService.getQuizzes();
            for (Quiz q : quizzes) {
                tableModel.addRow(new Object[]{q.getQuizId(), q.getTitle(), q.getDifficulty()});
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame,
                    "Failed to load quizzes: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void showAddQuizDialog() {
        JTextField titleField = new JTextField(20);
        JComboBox<String> difficultyBox = new JComboBox<>(new String[]{"Easy", "Medium", "Hard"});

        JPanel panel = new JPanel(new GridLayout(2, 2, 8, 8));
        panel.add(new JLabel("Quiz Title:"));
        panel.add(titleField);
        panel.add(new JLabel("Difficulty:"));
        panel.add(difficultyBox);

        int result = JOptionPane.showConfirmDialog(frame, panel,
                "Add New Quiz", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (result == JOptionPane.OK_OPTION) {
            String quizTitle = titleField.getText().trim();
            String difficulty = (String) difficultyBox.getSelectedItem();

            if (quizTitle.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Title cannot be empty.",
                        "Validation Error", JOptionPane.WARNING_MESSAGE);
                return;
            }

            try {
                Quiz quiz = new Quiz(0, quizTitle, difficulty);
                if (quizService.addQuiz(quiz)) {
                    JOptionPane.showMessageDialog(frame, "Quiz added successfully!");
                    refreshTable();
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(frame, "Failed: " + e.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void deleteSelectedQuiz() {
        int selectedRow = quizTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(frame, "Select a quiz to delete.",
                    "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int quizId = (int) tableModel.getValueAt(selectedRow, 0);
        String quizTitle = (String) tableModel.getValueAt(selectedRow, 1);

        int confirm = JOptionPane.showConfirmDialog(frame,
                "Delete quiz '" + quizTitle + "' and ALL its questions?",
                "Confirm Delete", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                quizService.deleteQuiz(quizId); // cascades to questions
                JOptionPane.showMessageDialog(frame, "Quiz deleted.");
                refreshTable();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(frame, "Failed: " + e.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void showAddQuestionDialog() {
        int selectedRow = quizTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(frame,
                    "Select a quiz first to add questions to.",
                    "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int quizId = (int) tableModel.getValueAt(selectedRow, 0);
        String quizTitle = (String) tableModel.getValueAt(selectedRow, 1);

        JTextField questionField = new JTextField(25);
        JTextField opt1 = new JTextField(15);
        JTextField opt2 = new JTextField(15);
        JTextField opt3 = new JTextField(15);
        JTextField opt4 = new JTextField(15);
        JComboBox<String> correctBox = new JComboBox<>(new String[]{"1", "2", "3", "4"});

        JPanel panel = new JPanel(new GridLayout(7, 2, 8, 6));
        panel.add(new JLabel("Quiz:"));
        panel.add(new JLabel(quizTitle));
        panel.add(new JLabel("Question Text:"));
        panel.add(questionField);
        panel.add(new JLabel("Option 1:"));
        panel.add(opt1);
        panel.add(new JLabel("Option 2:"));
        panel.add(opt2);
        panel.add(new JLabel("Option 3:"));
        panel.add(opt3);
        panel.add(new JLabel("Option 4:"));
        panel.add(opt4);
        panel.add(new JLabel("Correct Option (1-4):"));
        panel.add(correctBox);

        int result = JOptionPane.showConfirmDialog(frame, panel,
                "Add Question to '" + quizTitle + "'",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (result == JOptionPane.OK_OPTION) {
            String qText = questionField.getText().trim();
            String o1 = opt1.getText().trim();
            String o2 = opt2.getText().trim();
            String o3 = opt3.getText().trim();
            String o4 = opt4.getText().trim();
            int correct = Integer.parseInt((String) correctBox.getSelectedItem());

            if (qText.isEmpty() || o1.isEmpty() || o2.isEmpty() || o3.isEmpty() || o4.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "All fields are required.",
                        "Validation Error", JOptionPane.WARNING_MESSAGE);
                return;
            }

            try {
                Question q = new Question(0, quizId, qText,
                        new String[]{o1, o2, o3, o4}, correct);
                if (quizService.addQuestion(q)) {
                    JOptionPane.showMessageDialog(frame, "Question added!");
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(frame, "Failed: " + e.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
