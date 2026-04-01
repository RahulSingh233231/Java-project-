import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TemperatureConverter extends JFrame implements ActionListener {

    JLabel label;
    JTextField textField;
    JButton cToFButton, fToCButton;

    TemperatureConverter() {

        setTitle("Temperature Converter");
        setSize(350, 200);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Label
        label = new JLabel("Enter Temperature:");
        label.setBounds(80, 20, 200, 25);
        add(label);

        // TextField
        textField = new JTextField();
        textField.setBounds(80, 50, 180, 25);
        add(textField);

        // Buttons
        cToFButton = new JButton("C → F");
        cToFButton.setBounds(50, 100, 100, 30);
        cToFButton.addActionListener(this);
        add(cToFButton);

        fToCButton = new JButton("F → C");
        fToCButton.setBounds(170, 100, 100, 30);
        fToCButton.addActionListener(this);
        add(fToCButton);

        setVisible(true);
    }

    public static void main(String[] args) {
        new TemperatureConverter();
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        try {
            double temp = Double.parseDouble(textField.getText());

            if (e.getSource() == cToFButton) {
                double result = (temp * 9 / 5) + 32;
                JOptionPane.showMessageDialog(this, "Fahrenheit: " + result);
            }

            if (e.getSource() == fToCButton) {
                double result = (temp - 32) * 5 / 9;
                JOptionPane.showMessageDialog(this, "Celsius: " + result);
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Enter a valid number!");
        }
    }
}
