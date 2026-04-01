import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class QuizApp extends JFrame implements ActionListener {

    JLabel questionLabel;
    JRadioButton opt1, opt2, opt3, opt4;
    JButton nextBtn, prevBtn, submitBtn;
    ButtonGroup group;

    int current = 0;
    int score = 0;

    // Questions
    String[] questions = {
        "1. Java is a ___ language?",
        "2. Which is not OOP concept?",
        "3. JVM stands for?",
        "4. Which keyword is used for inheritance?",
        "5. Which package is used for Swing?"
    };

    String[][] options = {
        {"Programming", "Markup", "Styling", "None"},
        {"Encapsulation", "Polymorphism", "Compilation", "Inheritance"},
        {"Java Virtual Machine", "Java Variable Method", "Joint VM", "None"},
        {"extends", "implements", "inherits", "super"},
        {"java.swing", "javax.swing", "java.awt", "swing"}
    };

    int[] answers = {0, 2, 0, 0, 1}; // correct option index

    int[] userAnswers = new int[questions.length];

    public QuizApp() {
        setTitle("Quiz App");
        setSize(500, 300);
        setLayout(new BorderLayout(10, 10));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        questionLabel = new JLabel();
        add(questionLabel, BorderLayout.NORTH);

        // Options
        JPanel panel = new JPanel(new GridLayout(4, 1));
        opt1 = new JRadioButton();
        opt2 = new JRadioButton();
        opt3 = new JRadioButton();
        opt4 = new JRadioButton();

        group = new ButtonGroup();
        group.add(opt1);
        group.add(opt2);
        group.add(opt3);
        group.add(opt4);

        panel.add(opt1);
        panel.add(opt2);
        panel.add(opt3);
        panel.add(opt4);

        add(panel, BorderLayout.CENTER);

        // Buttons
        JPanel btnPanel = new JPanel();

        prevBtn = new JButton("Previous");
        nextBtn = new JButton("Next");
        submitBtn = new JButton("Submit");

        prevBtn.addActionListener(this);
        nextBtn.addActionListener(this);
        submitBtn.addActionListener(this);

        btnPanel.add(prevBtn);
        btnPanel.add(nextBtn);
        btnPanel.add(submitBtn);

        add(btnPanel, BorderLayout.SOUTH);

        // Initialize user answers
        for (int i = 0; i < userAnswers.length; i++) {
            userAnswers[i] = -1;
        }

        loadQuestion();
        setVisible(true);
    }

    void loadQuestion() {
        group.clearSelection();

        questionLabel.setText(questions[current]);
        opt1.setText(options[current][0]);
        opt2.setText(options[current][1]);
        opt3.setText(options[current][2]);
        opt4.setText(options[current][3]);

        // Restore previous selection
        if (userAnswers[current] != -1) {
            switch (userAnswers[current]) {
                case 0: opt1.setSelected(true); break;
                case 1: opt2.setSelected(true); break;
                case 2: opt3.setSelected(true); break;
                case 3: opt4.setSelected(true); break;
            }
        }
    }

    int getSelectedOption() {
        if (opt1.isSelected()) return 0;
        if (opt2.isSelected()) return 1;
        if (opt3.isSelected()) return 2;
        if (opt4.isSelected()) return 3;
        return -1;
    }

    public void actionPerformed(ActionEvent e) {

        // Save current answer
        userAnswers[current] = getSelectedOption();

        if (e.getSource() == nextBtn) {
            if (current < questions.length - 1) {
                current++;
                loadQuestion();
            }
        }

        if (e.getSource() == prevBtn) {
            if (current > 0) {
                current--;
                loadQuestion();
            }
        }

        if (e.getSource() == submitBtn) {
            score = 0;
            for (int i = 0; i < questions.length; i++) {
                if (userAnswers[i] == answers[i]) {
                    score++;
                }
            }

            JOptionPane.showMessageDialog(this,
                    "Your Score: " + score + "/" + questions.length);
        }
    }

    public static void main(String[] args) {
        new QuizApp();
    }
}
