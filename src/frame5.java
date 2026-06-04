import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class frame5 extends JFrame implements ActionListener{

    JLabel memberHeader = new JLabel("Mga Miyembro", SwingConstants.CENTER);
    JLabel member1 = new JLabel("Catague, Elljah", SwingConstants.CENTER);
    JLabel member2 = new JLabel("Dizon, Luis", SwingConstants.CENTER);
    JLabel member3 = new JLabel("Gallardo, Bryce", SwingConstants.CENTER);
    JLabel member4 = new JLabel("Navidad, Daren", SwingConstants.CENTER);
    JLabel member5 = new JLabel("Palanca, Louie", SwingConstants.CENTER);

    JPanel members = new JPanel();
    JPanel btn = new JPanel();

    JButton backBtn = new JButton("Bumalik");
    JButton exit = new JButton("Umalis");
    
    frame5() {
        setTitle("Aktibidad Blg. 7: Tranmutasyon ng Damdamin");
        setSize(450, 300);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(3, 1));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        memberHeader.setFont(new Font("Montserrat", Font.BOLD, 20));
        add(memberHeader);

        members.setLayout(new GridLayout(5, 1));
        members.add(member1); member1.setFont(new Font("Montserrat", Font.ITALIC, 18));
        members.add(member2); member2.setFont(new Font("Montserrat", Font.ITALIC, 18));
        members.add(member3); member3.setFont(new Font("Montserrat", Font.ITALIC, 18));
        members.add(member4); member4.setFont(new Font("Montserrat", Font.ITALIC, 18));
        members.add(member5); member5.setFont(new Font("Montserrat", Font.ITALIC, 18));
        add(members);
        
        btn.add(backBtn);
            backBtn.addActionListener(this);
            backBtn.setMnemonic('B');
            backBtn.setFont(new Font("Montserrat", Font.BOLD, 16));
        btn.add(exit);
            exit.addActionListener(this);
            exit.setMnemonic('U');
            exit.setFont(new Font("Montserrat", Font.BOLD, 16));
        add(btn);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent a) {
        if(a.getSource() == backBtn) {
        	setVisible(false);
            new frame1();
        }
        if(a.getSource() == exit) {
            System.exit(0);
        }
    }
}