import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.net.URL;

public class frame4 extends JFrame implements ActionListener {

	JFrame gifFrame;
    JLabel emotionName = new JLabel("Emosyong napili: ");
    JLabel emotionLevel = new JLabel("Lebel ng emosyon: [1 - 3]");
    JLabel msg1 = new JLabel("Alam namin, grabe ang nararamdaman mo ngayon.");
    JLabel msg2 = new JLabel("Pero tandaan: ang pinakamadilim na gabi ay may bukang-liwayway.");
    JLabel msg3 = new JLabel("Gamitin mo ang hiya bilang gatilyo para bumago at lumago.");
    JLabel msg4 = new JLabel("Ang mga bayani ay natutumba rin — pero bumabangon sila!");
    JLabel msg5 = new JLabel("Ikaw ang may kontrol sa iyong susunod na kabanata.");

    JPanel title = new JPanel();
    JPanel level = new JPanel();
    JPanel messages = new JPanel();
    JPanel btn = new JPanel();

    JTextField emotionTxt = new JTextField(15);
    JTextField emotionLevelTxt = new JTextField(15);

    JButton input = new JButton("Palitan ang lebel");
    JButton exit = new JButton("Umalis");

    frame4(String name, int levelPick) {
        setTitle("Aktibidad Blg. 7: Tranmutasyon ng Damdamin");
        setSize(500,350);
        setLocationRelativeTo(null);
        setLayout(new FlowLayout(FlowLayout.CENTER));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        title.add(emotionName);
            emotionName.setFont(new Font("Montserrat", Font.BOLD, 18));
        title.add(emotionTxt);
            emotionTxt.setFont(new Font("Montserrat", Font.PLAIN, 18));
            emotionTxt.setEditable(false);
            emotionTxt.setText(name);
        add(title);

        level.add(emotionLevel);
            emotionLevel.setFont(new Font("Montserrat", Font.BOLD, 18));
        level.add(emotionLevelTxt);
            emotionLevelTxt.setFont(new Font("Montserrat", Font.PLAIN, 18));
            emotionLevelTxt.setText(String.valueOf(levelPick));
            emotionLevelTxt.setEditable(false);
        add(level);

        messages.setLayout(new GridLayout(5, 1));
        msg1.setFont(new Font("Montserrat", Font.ITALIC, 16));
        msg2.setFont(new Font("Montserrat", Font.ITALIC, 16));
        msg3.setFont(new Font("Montserrat", Font.ITALIC, 16));
        msg4.setFont(new Font("Montserrat", Font.ITALIC, 16));
        msg5.setFont(new Font("Montserrat", Font.ITALIC, 16));
        msg1.setHorizontalAlignment(SwingConstants.CENTER);
        msg2.setHorizontalAlignment(SwingConstants.CENTER);
        msg3.setHorizontalAlignment(SwingConstants.CENTER);
        msg4.setHorizontalAlignment(SwingConstants.CENTER);
        msg5.setHorizontalAlignment(SwingConstants.CENTER);
        messages.add(msg1);
        messages.add(msg2);
        messages.add(msg3);
        messages.add(msg4);
        messages.add(msg5);
        add(messages);

        btn.add(input);
            input.addActionListener(this);
            input.setMnemonic('P');
            input.setFont(new Font("Montserrat", Font.BOLD, 16));
        btn.add(exit);
            exit.addActionListener(this);
            exit.setMnemonic('U');
            exit.setFont(new Font("Montserrat", Font.BOLD, 16));
        add(btn);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent a) {
        frame1 fr1 = new frame1();
        String emotionPick = emotionTxt.getText();

        if (a.getSource() == input) {
            fr1.emotionTxt.setText(emotionPick);
            fr1.emotionTxt.setEditable(true);
            fr1.emotionLevelTxt.setText("");
            fr1.emotionLevelTxt.requestFocus();
            if (gifFrame != null) gifFrame.setVisible(false);
            setVisible(false);
        }
        if (a.getSource() == exit) {
            System.exit(0);
        }
    }
}