package ui;

import model.Result;
import service.ResultService;
import util.Session;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.List;

public class HistoryPanel extends JPanel {

    public HistoryPanel(MainFrame frame) {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Title
        JLabel title = new JLabel("Quiz History", JLabel.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 20));
        add(title, BorderLayout.NORTH);

        // Results table
        ResultService resultService = new ResultService();
        List<Result> results = resultService.getResults(Session.getUser().getUserId());

        String[] columns = {"#", "Quiz ID", "Score", "Date"};
        DefaultTableModel tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // read-only table
            }
        };

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        int row = 1;
        for (Result r : results) {
            tableModel.addRow(new Object[]{
                    row++,
                    r.getQuizId(),
                    r.getScore(),
                    r.getDate() != null ? sdf.format(r.getDate()) : "N/A"
            });
        }

        JTable table = new JTable(tableModel);
        table.setFont(new Font("SansSerif", Font.PLAIN, 13));
        table.setRowHeight(25);
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 13));

        if (results.isEmpty()) {
            add(new JLabel("No quiz history yet. Take a quiz first!", JLabel.CENTER),
                    BorderLayout.CENTER);
        } else {
            add(new JScrollPane(table), BorderLayout.CENTER);
        }

        // Back button
        JButton back = new JButton("Back to Dashboard");
        back.setFont(new Font("SansSerif", Font.BOLD, 14));

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bottomPanel.add(back);
        add(bottomPanel, BorderLayout.SOUTH);

        back.addActionListener(e -> frame.setPanel(new DashboardPanel(frame)));
    }
}
