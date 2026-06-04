import javax.swing.*;
import java.awt.*;
import java.net.URL;

public class frame6 extends JFrame {
    frame6(JFrame sibling) {
        setTitle("Transmutasyon - Level 1");
        setSize(300, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel gifLabel = new JLabel();
        gifLabel.setHorizontalAlignment(SwingConstants.CENTER);
        try {
            URL gifUrl = new URL("https://media.giphy.com/media/l0MYt5jPR6QX5pnqM/giphy.gif");
            gifLabel.setIcon(new ImageIcon(gifUrl));
        } catch (Exception e) {
            gifLabel.setText("[GIF unavailable]");
        }

        add(gifLabel, BorderLayout.CENTER);
        setLocation(sibling.getX() + sibling.getWidth(), sibling.getY());
        setVisible(true);
    }
}