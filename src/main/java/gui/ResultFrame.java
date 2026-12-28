package gui;


import model.Question;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Map;

public class ResultFrame extends JFrame {

    public ResultFrame(
            List<Question> questions,
            Map<Integer, String> answers,
            int score,
            int timeTaken,
            int resultId,
            int userId) {

        setTitle("Online Examination - Result");
        setSize(750, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new BorderLayout(15, 15));

        panel.setBackground(new Color(235, 243, 255));

        panel.setBorder(
                BorderFactory.createEmptyBorder(20, 25, 20, 25)
        );

        JLabel heading = new JLabel(
                "EXAMINATION RESULT",
                SwingConstants.CENTER
        );

        heading.setFont(
                new Font("Arial", Font.BOLD, 26)
        );

        panel.add(heading, BorderLayout.NORTH);

        int total = questions.size();

        int incorrect = total - score;

        int minutes = timeTaken / 60;

        int seconds = timeTaken % 60;

        JTextArea resultArea = new JTextArea();

        resultArea.setEditable(false);

        resultArea.setFont(
                new Font("Monospaced", Font.PLAIN, 14)
        );

        resultArea.setText(
                "             EXAM SUMMARY\n" +
                        "========================================\n\n" +

                        "Result ID       : " + resultId + "\n" +
                        "Total Questions : " + total + "\n" +
                        "Correct Answers : " + score + "\n" +
                        "Incorrect       : " + incorrect + "\n" +
                        "Percentage      : " +
                        String.format("%.2f", score * 100.0 / total) + "%\n" +
                        "Time Taken      : " +
                        String.format("%02d:%02d", minutes, seconds) +
                        "\n\n" +

                        "========================================\n" +
                        "           ANSWER BREAKDOWN\n" +
                        "========================================\n\n"
        );

        for (int i = 0; i < questions.size(); i++) {

            Question q = questions.get(i);

            String selected = answers.get(q.getId());

            String correct = q.getCorrectAnswer();

            boolean isCorrect = selected != null &&
                    selected.equalsIgnoreCase(correct);

            resultArea.append(
                    "Question " + (i + 1) + ": " +
                            q.getQuestionText() + "\n"
            );

            resultArea.append(
                    "Your Answer: " +
                            (selected == null ? "Not Answered" : selected) +
                            "\n"
            );

            resultArea.append(
                    "Correct Answer: " + correct + "\n"
            );

            resultArea.append(
                    "Status: " +
                            (isCorrect ? "CORRECT" : "INCORRECT") +
                            "\n\n"
            );
        }

        JScrollPane scrollPane = new JScrollPane(resultArea);

        panel.add(scrollPane, BorderLayout.CENTER);

        JButton logoutButton = new JButton("LOGOUT");

        logoutButton.setFont(
                new Font("Arial", Font.BOLD, 15)
        );

        logoutButton.addActionListener(e -> {

            dispose();

            new LoginFrame();
        });

        JPanel bottomPanel = new JPanel();

        bottomPanel.setOpaque(false);

        bottomPanel.add(logoutButton);

        panel.add(bottomPanel, BorderLayout.SOUTH);

        add(panel);

        setVisible(true);
    }
}
