import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DigitalClock {

    public static void main(String[] args) {

        // Create Frame
        JFrame frame = new JFrame("Digital Clock");
        frame.setSize(400, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout());

        // Create Label
        JLabel clockLabel = new JLabel();
        clockLabel.setFont(new Font("Arial", Font.BOLD, 40));
        clockLabel.setForeground(Color.BLUE);

        frame.add(clockLabel);

        // Time format
        SimpleDateFormat sdf = new SimpleDateFormat("hh:mm:ss a");

        // Timer (updates every second)
        Timer timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Date date = new Date();
                clockLabel.setText(sdf.format(date));
            }
        });

        timer.start(); // Start timer

        frame.setVisible(true);
    }
}
