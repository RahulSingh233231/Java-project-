import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginScreen extends JFrame implements ActionListener {

    JLabel userLabel, passLabel;
    JTextField userText;
    JPasswordField passText;
    JButton loginButton;

    LoginScreen() {

        setTitle("Login Form");
        setSize(350, 200);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Username Label
        userLabel = new JLabel("Username:");
        userLabel.setBounds(30, 30, 80, 25);
        add(userLabel);

        // Username Field
        userText = new JTextField();
        userText.setBounds(120, 30, 150, 25);
        add(userText);

        // Password Label
        passLabel = new JLabel("Password:");
        passLabel.setBounds(30, 70, 80, 25);
        add(passLabel);

        // Password Field
        passText = new JPasswordField();
        passText.setBounds(120, 70, 150, 25);
        add(passText);

        // Login Button
        loginButton = new JButton("Login");
        loginButton.setBounds(120, 110, 100, 30);
        loginButton.addActionListener(this);
        add(loginButton);

        setVisible(true);
    }

    public static void main(String[] args) {
        new LoginScreen();
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String username = userText.getText();
        String password = new String(passText.getPassword());

        // Simple validation
        if (username.equals("admin") && password.equals("1234")) {
            JOptionPane.showMessageDialog(this, "Login Successful!");
        } else {
            JOptionPane.showMessageDialog(this, "Invalid Username or Password!");
        }
    }
}