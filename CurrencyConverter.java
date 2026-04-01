import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CurrencyConverter extends JFrame implements ActionListener {

    JTextField amountField, resultField;
    JComboBox<String> fromCurrency, toCurrency;
    JButton convertBtn;

    // Fixed rates (relative to USD)
    double usd = 1.0;
    double inr = 83.0;
    double eur = 0.92;
    double gbp = 0.78;

    public CurrencyConverter() {
        setTitle("Currency Converter");
        setSize(350, 250);
        setLayout(new GridLayout(5, 2, 10, 10));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Components
        add(new JLabel("Amount:"));
        amountField = new JTextField();
        add(amountField);

        add(new JLabel("From:"));
        fromCurrency = new JComboBox<>(new String[]{"USD", "INR", "EUR", "GBP"});
        add(fromCurrency);

        add(new JLabel("To:"));
        toCurrency = new JComboBox<>(new String[]{"USD", "INR", "EUR", "GBP"});
        add(toCurrency);

        convertBtn = new JButton("Convert");
        convertBtn.addActionListener(this);
        add(convertBtn);

        resultField = new JTextField();
        resultField.setEditable(false);
        add(resultField);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        try {
            double amount = Double.parseDouble(amountField.getText());

            String from = (String) fromCurrency.getSelectedItem();
            String to = (String) toCurrency.getSelectedItem();

            // Convert to USD first
            double amountInUSD = amount / getRate(from);

            // Convert USD to target
            double result = amountInUSD * getRate(to);

            resultField.setText(String.format("%.2f", result));

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Invalid input!");
        }
    }

    double getRate(String currency) {
        switch (currency) {
            case "USD": return usd;
            case "INR": return inr;
            case "EUR": return eur;
            case "GBP": return gbp;
        }
        return 1.0;
    }

    public static void main(String[] args) {
        new CurrencyConverter();
    }
}
