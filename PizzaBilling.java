import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PizzaBilling extends JFrame implements ActionListener {

    JCheckBox pizza, burger, pasta;
    JTextField qtyPizza, qtyBurger, qtyPasta;
    JButton calculateBtn;
    JTextArea billArea;

    public PizzaBilling() {
        setTitle("Food Billing System");
        setSize(450, 400);
        setLayout(new BorderLayout(10, 10));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Top Panel (Items)
        JPanel panel = new JPanel(new GridLayout(4, 3, 10, 10));

        panel.add(new JLabel("Item"));
        panel.add(new JLabel("Select"));
        panel.add(new JLabel("Quantity"));

        pizza = new JCheckBox("Pizza (₹200)");
        burger = new JCheckBox("Burger (₹100)");
        pasta = new JCheckBox("Pasta (₹150)");

        qtyPizza = new JTextField("0");
        qtyBurger = new JTextField("0");
        qtyPasta = new JTextField("0");

        panel.add(new JLabel("Pizza"));
        panel.add(pizza);
        panel.add(qtyPizza);

        panel.add(new JLabel("Burger"));
        panel.add(burger);
        panel.add(qtyBurger);

        panel.add(new JLabel("Pasta"));
        panel.add(pasta);
        panel.add(qtyPasta);

        add(panel, BorderLayout.NORTH);

        // Button
        calculateBtn = new JButton("Generate Bill");
        calculateBtn.addActionListener(this);
        add(calculateBtn, BorderLayout.CENTER);

        // Bill Area
        billArea = new JTextArea();
        billArea.setEditable(false);
        add(new JScrollPane(billArea), BorderLayout.SOUTH);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        try {
            int total = 0;
            StringBuilder bill = new StringBuilder("----- BILL -----\n");

            if (pizza.isSelected()) {
                int qty = Integer.parseInt(qtyPizza.getText());
                int price = qty * 200;
                total += price;
                bill.append("Pizza x ").append(qty).append(" = ₹").append(price).append("\n");
            }

            if (burger.isSelected()) {
                int qty = Integer.parseInt(qtyBurger.getText());
                int price = qty * 100;
                total += price;
                bill.append("Burger x ").append(qty).append(" = ₹").append(price).append("\n");
            }

            if (pasta.isSelected()) {
                int qty = Integer.parseInt(qtyPasta.getText());
                int price = qty * 150;
                total += price;
                bill.append("Pasta x ").append(qty).append(" = ₹").append(price).append("\n");
            }

            bill.append("\nTotal = ₹").append(total);
            billArea.setText(bill.toString());

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Enter valid quantities!");
        }
    }

    public static void main(String[] args) {
        new PizzaBilling();
    }
}
