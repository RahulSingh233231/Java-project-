import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class GuessingGame extends JFrame implements ActionListener {

    JLabel instructionLabel, attemptLabel;
    JTextField guessField;
    JButton guessButton;

    int numberToGuess;
    int attempts = 0;

    GuessingGame() {

        setTitle("Number Guessing Game");
        setSize(350, 200);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Generate random number (1–100)
        Random rand = new Random();
        numberToGuess = rand.nextInt(100) + 1;

        // Instruction Label
        instructionLabel = new JLabel("Guess a number (1-100):");
        instructionLabel.setBounds(50, 20, 200, 25);
        add(instructionLabel);

        // Text Field
        guessField = new JTextField();
        guessField.setBounds(80, 50, 150, 25);
        add(guessField);

        // Button
        guessButton = new JButton("Guess");
        guessButton.setBounds(110, 90, 100, 30);
        guessButton.addActionListener(this);
        add(guessButton);

        // Attempt Label
        attemptLabel = new JLabel("Attempts: 0");
        attemptLabel.setBounds(120, 130, 100, 25);
        add(attemptLabel);

        setVisible(true);
    }

    public static void main(String[] args) {
        new GuessingGame();
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        try {
            int userGuess = Integer.parseInt(guessField.getText());
            attempts++;

            if (userGuess < numberToGuess) {
                JOptionPane.showMessageDialog(this, "Too Low!");
            } else if (userGuess > numberToGuess) {
                JOptionPane.showMessageDialog(this, "Too High!");
            } else {
                JOptionPane.showMessageDialog(this,
                        "Correct! You guessed it in " + attempts + " attempts.");

                // Reset game
                numberToGuess = new Random().nextInt(100) + 1;
                attempts = 0;
            }

            attemptLabel.setText("Attempts: " + attempts);
            guessField.setText("");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Enter a valid number!");
        }
    }
}
