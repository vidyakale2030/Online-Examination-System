package gui;

import dao.QuestionDAO;
import database.DBConnection;
import model.Question;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.*;

public class ExamFrame extends JFrame {

    private int userId;

    private java.util.List<Question> questions;

    private Map<Integer, String> answers = new HashMap<>();

    private int currentIndex = 0;

    private int remainingSeconds = 30 * 60;

    private int startSeconds = 30 * 60;

    private boolean submitted = false;

    private javax.swing.Timer timer;

    private JLabel questionNumberLabel;
    private JLabel timerLabel;
    private JLabel questionLabel;

    private JRadioButton optionA;
    private JRadioButton optionB;
    private JRadioButton optionC;
    private JRadioButton optionD;

    private ButtonGroup optionGroup;

    private JButton previousButton;
    private JButton nextButton;
    private JButton submitButton;

    public ExamFrame(int userId) {

        this.userId = userId;

        questions = new QuestionDAO().getAllQuestions();

        if (questions.isEmpty()) {

            JOptionPane.showMessageDialog(
                    null, "No questions available!"
            );

            dispose();
            new ProfileFrame(userId);
            return;
        }

        setTitle("Online Examination System");
        setSize(750, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        addWindowListener(new WindowAdapter() {

            @Override
            public void windowClosing(WindowEvent e) {

                int choice = JOptionPane.showConfirmDialog(
                        ExamFrame.this,
                        "Are you sure you want to quit the exam?\n" +
                                "Your exam will be submitted.",
                        "Quit Examination",
                        JOptionPane.YES_NO_OPTION
                );

                if (choice == JOptionPane.YES_OPTION) {
                    submitExam();
                }
            }
        });

        createUI();

        displayQuestion();

        startTimer();

        setVisible(true);
    }

    private void createUI() {

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));

        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(25, 30, 25, 30)
        );

        mainPanel.setBackground(new Color(235, 243, 255));

        JPanel topPanel = new JPanel(new BorderLayout());

        topPanel.setOpaque(false);

        questionNumberLabel = new JLabel();

        questionNumberLabel.setFont(
                new Font("Arial", Font.BOLD, 18)
        );

        timerLabel = new JLabel("Time: 30:00");

        timerLabel.setFont(
                new Font("Arial", Font.BOLD, 20)
        );

        timerLabel.setForeground(Color.RED);

        topPanel.add(questionNumberLabel, BorderLayout.WEST);

        topPanel.add(timerLabel, BorderLayout.EAST);

        mainPanel.add(topPanel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel();

        centerPanel.setLayout(
                new BoxLayout(centerPanel, BoxLayout.Y_AXIS)
        );

        centerPanel.setBackground(Color.WHITE);

        centerPanel.setBorder(
                BorderFactory.createEmptyBorder(25, 25, 25, 25)
        );

        questionLabel = new JLabel();

        questionLabel.setFont(
                new Font("Arial", Font.BOLD, 19)
        );

        optionA = new JRadioButton();
        optionB = new JRadioButton();
        optionC = new JRadioButton();
        optionD = new JRadioButton();

        JRadioButton[] options = {
                optionA, optionB, optionC, optionD
        };

        optionGroup = new ButtonGroup();

        for (JRadioButton option : options) {

            option.setFont(new Font("Arial", Font.PLAIN, 16));

            option.setBackground(Color.WHITE);

            option.setAlignmentX(Component.LEFT_ALIGNMENT);

            optionGroup.add(option);

            centerPanel.add(option);

            centerPanel.add(Box.createVerticalStrut(20));
        }

        questionLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        centerPanel.add(questionLabel, 0);

        centerPanel.add(Box.createVerticalStrut(30), 1);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 15, 5)
        );

        bottomPanel.setOpaque(false);

        previousButton = new JButton("Previous");

        nextButton = new JButton("Next");

        submitButton = new JButton("Submit Exam");

        bottomPanel.add(previousButton);
        bottomPanel.add(nextButton);
        bottomPanel.add(submitButton);

        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        previousButton.addActionListener(e -> previousQuestion());

        nextButton.addActionListener(e -> nextQuestion());

        submitButton.addActionListener(e -> confirmSubmit());

        add(mainPanel);
    }

    private void displayQuestion() {

        Question q = questions.get(currentIndex);

        questionNumberLabel.setText(
                "Question " + (currentIndex + 1) +
                        " of " + questions.size()
        );

        questionLabel.setText(
                "<html><div style='width:550px'>" +
                        q.getQuestionText() +
                        "</div></html>"
        );

        optionA.setText("A. " + q.getOptionA());

        optionB.setText("B. " + q.getOptionB());

        optionC.setText("C. " + q.getOptionC());

        optionD.setText("D. " + q.getOptionD());

        optionGroup.clearSelection();

        String selected = answers.get(q.getId());

        if (selected != null) {

            switch (selected) {

                case "A":
                    optionA.setSelected(true);
                    break;

                case "B":
                    optionB.setSelected(true);
                    break;

                case "C":
                    optionC.setSelected(true);
                    break;

                case "D":
                    optionD.setSelected(true);
                    break;
            }
        }

        previousButton.setEnabled(currentIndex > 0);

        nextButton.setEnabled(
                currentIndex < questions.size() - 1
        );
    }

    private void saveAnswer() {

        Question q = questions.get(currentIndex);

        String selected = null;

        if (optionA.isSelected()) selected = "A";

        if (optionB.isSelected()) selected = "B";

        if (optionC.isSelected()) selected = "C";

        if (optionD.isSelected()) selected = "D";

        if (selected == null) {
            answers.remove(q.getId());
        } else {
            answers.put(q.getId(), selected);
        }
    }

    private void nextQuestion() {

        saveAnswer();

        if (currentIndex < questions.size() - 1) {

            currentIndex++;

            displayQuestion();
        }
    }

    private void previousQuestion() {

        saveAnswer();

        if (currentIndex > 0) {

            currentIndex--;

            displayQuestion();
        }
    }

    private void startTimer() {

        timer = new javax.swing.Timer(1000, e -> {
            remainingSeconds--;

            int minutes = remainingSeconds / 60;

            int seconds = remainingSeconds % 60;

            timerLabel.setText(
                    String.format("Time: %02d:%02d", minutes, seconds)
            );

            if (remainingSeconds <= 0) {

                timer.stop();

                JOptionPane.showMessageDialog(
                        this,
                        "Time is over! Your exam will be submitted."
                );

                submitExam();
            }
        });

        timer.start();
    }

    private void confirmSubmit() {

        saveAnswer();

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to submit the examination?",
                "Confirm Submission",
                JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {

            submitExam();
        }
    }

    private void submitExam() {

        if (submitted) return;

        saveAnswer();

        submitted = true;

        if (timer != null) {
            timer.stop();
        }

        int score = 0;

        for (Question q : questions) {

            String selected = answers.get(q.getId());

            if (selected != null &&
                    selected.equalsIgnoreCase(q.getCorrectAnswer())) {

                score++;
            }
        }

        int timeTaken = startSeconds - remainingSeconds;

        int resultId = saveResult(score, timeTaken);

        dispose();

        new ResultFrame(
                questions,
                answers,
                score,
                timeTaken,
                resultId,
                userId
        );
    }

    private int saveResult(int score, int timeTaken) {

        String sql = "INSERT INTO exam_results " +
                "(user_id, score, total_questions, time_taken_seconds) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS
             )) {

            ps.setInt(1, userId);
            ps.setInt(2, score);
            ps.setInt(3, questions.size());
            ps.setInt(4, timeTaken);

            ps.executeUpdate();

            int resultId = -1;

            try (ResultSet rs = ps.getGeneratedKeys()) {

                if (rs.next()) {
                    resultId = rs.getInt(1);
                }
            }

            if (resultId == -1) {
                throw new SQLException("Could not generate result ID.");
            }

            String answerSql = "INSERT INTO student_answers " +
                    "(result_id, question_id, selected_answer, " +
                    "correct_answer, is_correct) VALUES (?, ?, ?, ?, ?)";

            try (PreparedStatement answerPS =
                         con.prepareStatement(answerSql)) {

                for (Question q : questions) {

                    String selected = answers.get(q.getId());

                    boolean correct = selected != null &&
                            selected.equalsIgnoreCase(q.getCorrectAnswer());

                    answerPS.setInt(1, resultId);
                    answerPS.setInt(2, q.getId());
                    answerPS.setString(3, selected);
                    answerPS.setString(4, q.getCorrectAnswer());
                    answerPS.setBoolean(5, correct);

                    answerPS.addBatch();
                }

                answerPS.executeBatch();
            }

            return resultId;

        } catch (Exception e) {

            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    this,
                    "Result could not be saved: " + e.getMessage()
            );

            return -1;
        }
    }
}
