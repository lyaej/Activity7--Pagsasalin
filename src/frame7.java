import javax.swing.*;
import java.awt.*;
import java.net.URL;

public class frame7 extends JFrame {
    frame7(JFrame sibling) {
        setTitle("Transmutasyon - Level 2");
        setSize(300, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel gifLabel = new JLabel();
        gifLabel.setHorizontalAlignment(SwingConstants.CENTER);
        try {
            URL gifUrl = new URL("https://media.giphy.com/media/3o7TKSjRrfIPjeiVyM/giphy.gif");
            gifLabel.setIcon(new ImageIcon(gifUrl));
        } catch (Exception e) {
            gifLabel.setText("[GIF unavailable]");
        }

        add(gifLabel, BorderLayout.CENTER);
        setLocation(sibling.getX() + sibling.getWidth(), sibling.getY());
        setVisible(true);
    }
}