import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DigitalClock extends JFrame {

    JLabel timeLabel, dateLabel;

    public DigitalClock() {
        setTitle("Digital Clock");
        setSize(400, 200);
        setLayout(new GridLayout(2, 1));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Time Label
        timeLabel = new JLabel("", JLabel.CENTER);
        timeLabel.setFont(new Font("Arial", Font.BOLD, 40));
        timeLabel.setForeground(Color.BLUE);

        // Date Label
        dateLabel = new JLabel("", JLabel.CENTER);
        dateLabel.setFont(new Font("Arial", Font.PLAIN, 20));

        add(timeLabel);
        add(dateLabel);

        // Timer (updates every second)
        Timer timer = new Timer(1000, e -> updateTime());
        timer.start();

        setVisible(true);
    }

    void updateTime() {
        Date now = new Date();

        // Format time
        SimpleDateFormat timeFormat = new SimpleDateFormat("hh:mm:ss a");
        String time = timeFormat.format(now);

        // Format date
        SimpleDateFormat dateFormat = new SimpleDateFormat("EEEE, dd MMMM yyyy");
        String date = dateFormat.format(now);

        timeLabel.setText(time);
        dateLabel.setText(date);
    }

    public static void main(String[] args) {
        new DigitalClock();
    }
}
