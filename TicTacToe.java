import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TicTacToe extends JFrame implements ActionListener {

    JButton[] buttons = new JButton[9];
    boolean playerX = true; // true = X, false = O
    JLabel status;

    public TicTacToe() {
        setTitle("Tic-Tac-Toe");
        setSize(300, 350);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Status label
        status = new JLabel("Player X Turn", JLabel.CENTER);
        add(status, BorderLayout.NORTH);

        // Grid panel
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 3));

        for (int i = 0; i < 9; i++) {
            buttons[i] = new JButton("");
            buttons[i].setFont(new Font("Arial", Font.BOLD, 40));
            buttons[i].addActionListener(this);
            panel.add(buttons[i]);
        }

        add(panel, BorderLayout.CENTER);

        // Reset button
        JButton reset = new JButton("Reset");
        reset.addActionListener(e -> resetGame());
        add(reset, BorderLayout.SOUTH);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        JButton clicked = (JButton) e.getSource();

        if (!clicked.getText().equals("")) return;

        if (playerX) {
            clicked.setText("X");
            status.setText("Player O Turn");
        } else {
            clicked.setText("O");
            status.setText("Player X Turn");
        }

        playerX = !playerX;
        checkWinner();
    }

    void checkWinner() {
        String[][] wins = {
            {get(0), get(1), get(2)},
            {get(3), get(4), get(5)},
            {get(6), get(7), get(8)},
            {get(0), get(3), get(6)},
            {get(1), get(4), get(7)},
            {get(2), get(5), get(8)},
            {get(0), get(4), get(8)},
            {get(2), get(4), get(6)}
        };

        for (String[] line : wins) {
            if (!line[0].equals("") &&
                line[0].equals(line[1]) &&
                line[1].equals(line[2])) {

                JOptionPane.showMessageDialog(this,
                        "Player " + line[0] + " Wins!");
                resetGame();
                return;
            }
        }

        // Check draw
        boolean draw = true;
        for (JButton b : buttons) {
            if (b.getText().equals("")) {
                draw = false;
                break;
            }
        }

        if (draw) {
            JOptionPane.showMessageDialog(this, "It's a Draw!");
            resetGame();
        }
    }

    String get(int i) {
        return buttons[i].getText();
    }

    void resetGame() {
        for (JButton b : buttons) {
            b.setText("");
        }
        playerX = true;
        status.setText("Player X Turn");
    }

    public static void main(String[] args) {
        new TicTacToe();
    }
}
