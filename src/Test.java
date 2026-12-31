import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Test {
    private JFrame frame;
    private JPanel panel;
    private JLabel questionLabel, timerLabel, emojiLabel, statusLabel;
    private JRadioButton[] options;
    private JButton nextButton;
    private ButtonGroup group;
    private int currentQuestion = 0;
    private int correctAnswers = 0;
    private int incorrectAnswers = 0;
    private int skippedAnswers = 0;
    private int score = 0;
    private Timer questionTimer;
    private static final int SECONDS_PER_QUESTION = 15;
    private int timeLeft = SECONDS_PER_QUESTION;
    private final Random random = new Random();

    // List of questions (words, translations, and emojis)
    private String[][] questions = {
            {"Drill", "burğulaş", "🛠️"},
            {"Preview", "körib çiqiş", "👀"},
            {"Stand", "turiş", "🚶"},
            {"Impaired view", "köriş buzilgan", "👓"},
            {"Long jump", "uzunlikka sakraş", "🏃‍♂️"},
            {"Hurdle", "tösiq", "🏃‍♂️💨"},
            {"Helmet", "dubulğa", "⛑️"},
            {"Skates", "konkilar", "⛸️"},
            {"Glove", "qölqop", "🧤"},
            {"Shoulder pad", "yelka yostiği", "🏈"}
    };

    public Test() {
        frame = new JFrame("Test App");
        panel = new JPanel();
        panel.setLayout(new BorderLayout());

        // Top section (Question, Emoji, Status)
        JPanel topPanel = new JPanel(new GridLayout(3, 1));
        statusLabel = new JLabel("", SwingConstants.CENTER);
        questionLabel = new JLabel("", SwingConstants.CENTER);
        emojiLabel = new JLabel("", SwingConstants.CENTER);
        timerLabel = new JLabel("", SwingConstants.CENTER);

        topPanel.add(statusLabel);
        topPanel.add(questionLabel);
        topPanel.add(emojiLabel);

        // Bottom section (Options and Button)
        JPanel bottomPanel = new JPanel(new GridLayout(4, 1));
        options = new JRadioButton[3];
        group = new ButtonGroup();

        for (int i = 0; i < 3; i++) {
            options[i] = new JRadioButton();
            group.add(options[i]);
            bottomPanel.add(options[i]);
        }

        nextButton = new JButton("Next Question ->");
        nextButton.addActionListener(e -> nextQuestion());
        bottomPanel.add(nextButton);

        panel.add(topPanel, BorderLayout.NORTH);
        panel.add(timerLabel, BorderLayout.CENTER);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        frame.add(panel);
        frame.setSize(400, 350);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        loadQuestion();
    }

    // Load the questions and generate random answer choices
    private void loadQuestion() {
        if (currentQuestion >= questions.length) {
            showResult();
            return;
        }

        statusLabel.setText("Question: " + (currentQuestion + 1) + "/" + questions.length + "  |  Score: " + score);
        questionLabel.setText(questions[currentQuestion][0]);
        emojiLabel.setText(questions[currentQuestion][2]);
        String[] choices = generateChoices(currentQuestion);
        for (int i = 0; i < 3; i++) {
            options[i].setText(choices[i]);
            options[i].setSelected(false);
        }

        // Reset the countdown before showing it, so a new question never starts at "0 sec"
        timeLeft = SECONDS_PER_QUESTION;
        timerLabel.setText("Time: " + timeLeft + " sec");
        startTimer();
    }

    // Generate the correct answer plus two different wrong answers, in random order
    private String[] generateChoices(int questionIndex) {
        List<Integer> wrongIndexes = new ArrayList<>();
        for (int i = 0; i < questions.length; i++) {
            if (i != questionIndex) {
                wrongIndexes.add(i);
            }
        }
        Collections.shuffle(wrongIndexes, random);

        List<String> choices = new ArrayList<>();
        choices.add(questions[questionIndex][1]); // Correct answer
        choices.add(questions[wrongIndexes.get(0)][1]);
        choices.add(questions[wrongIndexes.get(1)][1]);
        Collections.shuffle(choices, random);

        return choices.toArray(new String[0]);
    }

    // Start the timer for each question
    private void startTimer() {
        if (questionTimer != null) {
            questionTimer.stop();
        }
        questionTimer = new Timer(1000, e -> {
            timeLeft--;
            timerLabel.setText("Time: " + timeLeft + " sec");
            if (timeLeft <= 0) {
                questionTimer.stop();
                nextQuestion();
            }
        });
        questionTimer.start();
    }

    // Move to the next question
    private void nextQuestion() {
        checkAnswer();
        currentQuestion++;
        group.clearSelection();
        loadQuestion();
    }

    // Check the selected answer
    private void checkAnswer() {
        if (group.getSelection() == null) {
            skippedAnswers++;
            return;
        }
        for (JRadioButton option : options) {
            if (option.isSelected()) {
                if (option.getText().equals(questions[currentQuestion][1])) {
                    correctAnswers++;
                    score += 10;
                } else {
                    incorrectAnswers++;
                }
                break;
            }
        }
    }

    // Show the final result
    private void showResult() {
        questionTimer.stop();
        JOptionPane.showMessageDialog(frame, "Test Completed!\nCorrect Answers: " + correctAnswers + "\nIncorrect Answers: " + incorrectAnswers + "\nSkipped: " + skippedAnswers + "\nTotal Score: " + score);
        System.exit(0);
    }

    public static void main(String[] args) {
        // Swing components must be created on the Event Dispatch Thread
        SwingUtilities.invokeLater(Test::new);
    }
}
