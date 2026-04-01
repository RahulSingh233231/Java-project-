import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;

public class ImageViewer extends JFrame implements ActionListener {

    JLabel imageLabel;
    JButton loadBtn, nextBtn, prevBtn;

    File[] imageFiles;
    int currentIndex = -1;

    public ImageViewer() {
        setTitle("Image Viewer");
        setSize(600, 500);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Image Display
        imageLabel = new JLabel("No Image", JLabel.CENTER);
        add(new JScrollPane(imageLabel), BorderLayout.CENTER);

        // Buttons
        JPanel panel = new JPanel();

        loadBtn = new JButton("Load");
        prevBtn = new JButton("Previous");
        nextBtn = new JButton("Next");

        loadBtn.addActionListener(this);
        prevBtn.addActionListener(this);
        nextBtn.addActionListener(this);

        panel.add(loadBtn);
        panel.add(prevBtn);
        panel.add(nextBtn);

        add(panel, BorderLayout.SOUTH);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        // LOAD IMAGE
        if (e.getSource() == loadBtn) {
            JFileChooser chooser = new JFileChooser();
            int option = chooser.showOpenDialog(this);

            if (option == JFileChooser.APPROVE_OPTION) {
                File selectedFile = chooser.getSelectedFile();

                File folder = selectedFile.getParentFile();

                // Filter image files
                imageFiles = folder.listFiles((dir, name) ->
                        name.toLowerCase().endsWith(".jpg") ||
                        name.toLowerCase().endsWith(".png") ||
                        name.toLowerCase().endsWith(".jpeg") ||
                        name.toLowerCase().endsWith(".gif")
                );

                // Find index of selected file
                for (int i = 0; i < imageFiles.length; i++) {
                    if (imageFiles[i].equals(selectedFile)) {
                        currentIndex = i;
                        break;
                    }
                }

                showImage();
            }
        }

        // NEXT
        if (e.getSource() == nextBtn && imageFiles != null) {
            currentIndex = (currentIndex + 1) % imageFiles.length;
            showImage();
        }

        // PREVIOUS
        if (e.getSource() == prevBtn && imageFiles != null) {
            currentIndex = (currentIndex - 1 + imageFiles.length) % imageFiles.length;
            showImage();
        }
    }

    void showImage() {
        if (currentIndex >= 0 && imageFiles != null) {
            ImageIcon icon = new ImageIcon(imageFiles[currentIndex].getAbsolutePath());

            // Scale image to fit label
            Image img = icon.getImage().getScaledInstance(
                    imageLabel.getWidth(),
                    imageLabel.getHeight(),
                    Image.SCALE_SMOOTH
            );

            imageLabel.setIcon(new ImageIcon(img));
            imageLabel.setText("");
        }
    }

    public static void main(String[] args) {
        new ImageViewer();
    }
}
