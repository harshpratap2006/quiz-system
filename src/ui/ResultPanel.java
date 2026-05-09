package ui;

import javax.swing.*;
import java.awt.*;

public class ResultPanel extends JPanel {

    public ResultPanel(MainFrame frame, int score, int total) {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        // Score display
        JLabel label = new JLabel("Your Score: " + score + " / " + total, JLabel.CENTER);
        label.setFont(new Font("SansSerif", Font.BOLD, 28));

        // Percentage
        double percentage = (total > 0) ? (score * 100.0 / total) : 0;
        JLabel percentLabel = new JLabel(String.format("%.1f%%", percentage), JLabel.CENTER);
        percentLabel.setFont(new Font("SansSerif", Font.PLAIN, 18));

        if (percentage >= 70) {
            percentLabel.setForeground(new Color(34, 139, 34)); // green
        } else if (percentage >= 40) {
            percentLabel.setForeground(new Color(200, 150, 0)); // amber
        } else {
            percentLabel.setForeground(Color.RED);
        }

        // Grade message
        String message;
        if (percentage >= 90) message = "Excellent! 🌟";
        else if (percentage >= 70) message = "Great job! 👍";
        else if (percentage >= 50) message = "Good effort!";
        else if (percentage >= 30) message = "Keep practicing!";
        else message = "Better luck next time!";

        JLabel gradeLabel = new JLabel(message, JLabel.CENTER);
        gradeLabel.setFont(new Font("SansSerif", Font.ITALIC, 16));

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        percentLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        gradeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        centerPanel.add(Box.createVerticalGlue());
        centerPanel.add(label);
        centerPanel.add(Box.createVerticalStrut(10));
        centerPanel.add(percentLabel);
        centerPanel.add(Box.createVerticalStrut(10));
        centerPanel.add(gradeLabel);
        centerPanel.add(Box.createVerticalGlue());

        add(centerPanel, BorderLayout.CENTER);

        // Back button
        JButton back = new JButton("Back to Dashboard");
        back.setFont(new Font("SansSerif", Font.BOLD, 14));

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bottomPanel.add(back);
        add(bottomPanel, BorderLayout.SOUTH);

        back.addActionListener(e -> frame.setPanel(new DashboardPanel(frame)));
    }
}