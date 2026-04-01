import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class StopwatchApp extends JFrame implements ActionListener {

    JLabel timeLabel;
    JButton startBtn, stopBtn, resetBtn, lapBtn;
    DefaultListModel<String> lapModel;
    JList<String> lapList;

    Timer timer;
    int milliseconds = 0;
    boolean running = false;

    public StopwatchApp() {
        setTitle("Stopwatch");
        setSize(400, 400);
        setLayout(new BorderLayout(10, 10));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Time Display
        timeLabel = new JLabel("00:00:00.000", JLabel.CENTER);
        timeLabel.setFont(new Font("Arial", Font.BOLD, 30));
        add(timeLabel, BorderLayout.NORTH);

        // Buttons Panel
        JPanel buttonPanel = new JPanel();

        startBtn = new JButton("Start");
        stopBtn = new JButton("Stop");
        resetBtn = new JButton("Reset");
        lapBtn = new JButton("Lap");

        startBtn.addActionListener(this);
        stopBtn.addActionListener(this);
        resetBtn.addActionListener(this);
        lapBtn.addActionListener(this);

        buttonPanel.add(startBtn);
        buttonPanel.add(stopBtn);
        buttonPanel.add(resetBtn);
        buttonPanel.add(lapBtn);

        add(buttonPanel, BorderLayout.CENTER);

        // Lap List
        lapModel = new DefaultListModel<>();
        lapList = new JList<>(lapModel);
        add(new JScrollPane(lapList), BorderLayout.SOUTH);

        // Timer (updates every 10 ms)
        timer = new Timer(10, e -> updateTime());

        setVisible(true);
    }

    void updateTime() {
        milliseconds += 10;

        int hrs = milliseconds / (1000 * 60 * 60);
        int mins = (milliseconds / (1000 * 60)) % 60;
        int secs = (milliseconds / 1000) % 60;
        int ms = milliseconds % 1000;

        String time = String.format("%02d:%02d:%02d.%03d", hrs, mins, secs, ms);
        timeLabel.setText(time);
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == startBtn && !running) {
            timer.start();
            running = true;
        }

        if (e.getSource() == stopBtn && running) {
            timer.stop();
            running = false;
        }

        if (e.getSource() == resetBtn) {
            timer.stop();
            running = false;
            milliseconds = 0;
            timeLabel.setText("00:00:00.000");
            lapModel.clear();
        }

        if (e.getSource() == lapBtn && running) {
            lapModel.addElement(timeLabel.getText());
        }
    }

    public static void main(String[] args) {
        new StopwatchApp();
    }
}
