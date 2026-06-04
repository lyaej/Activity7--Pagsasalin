import javax.swing.*;
import java.awt.*;
import java.net.URL;

public class frame8 extends JFrame {
    frame8(JFrame sibling) {
        setTitle("Transmutasyon - Level 3");
        setSize(300, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel gifLabel = new JLabel();
        gifLabel.setHorizontalAlignment(SwingConstants.CENTER);
        try {
            URL gifUrl = new URL("https://media.giphy.com/media/l3q2XhfQ8oCkm1Ts4/giphy.gif");
            gifLabel.setIcon(new ImageIcon(gifUrl));
        } catch (Exception e) {
            gifLabel.setText("[GIF unavailable]");
        }

        add(gifLabel, BorderLayout.CENTER);
        setLocation(sibling.getX() + sibling.getWidth(), sibling.getY());
        setVisible(true);
    }
}