import javax.swing.*;	
import java.awt.*;
import java.awt.event.*;

public class frame1 extends JFrame implements ActionListener{
	
	JLabel emotionName = new JLabel("Emosyong napili: ");
	JLabel emotionLevel = new JLabel("Lebel ng emosyon: [1 - 3]");
	
	JPanel title = new JPanel();
	JPanel level = new JPanel();
	JPanel btn = new JPanel();
	
	JTextField emotionTxt = new JTextField(15);
	JTextField emotionLevelTxt = new JTextField(15);
	
	JButton okBtn = new JButton("Okay");
	JButton exitBtn = new JButton("Umalis");
	JButton clearBtn = new JButton("Burahin");
	JButton memberBtn = new JButton("Mga miyembro");
	
	
	frame1() {
		setTitle("Aktibidad Blg. 7: Tranmutasyon ng Damdamin");
		setSize(500,250);
		setLocationRelativeTo(null);
		
		setLayout(new FlowLayout(FlowLayout.CENTER));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		title.add(emotionName);
			emotionName.setFont(new Font("Montserrat", Font.BOLD, 18));
		title.add(emotionTxt);
			emotionTxt.setFont(new Font("Montserrat", Font.PLAIN, 18));
		add(title);
		
		level.add(emotionLevel);
			emotionLevel.setFont(new Font("Montserrat", Font.BOLD, 18));
		level.add(emotionLevelTxt);
			emotionLevelTxt.setFont(new Font("Montserrat", Font.PLAIN, 18));
		add(level);

	
		btn.add(clearBtn);
			clearBtn.addActionListener(this);
			clearBtn.setMnemonic('B');
			clearBtn.setFont(new Font("Montserrat", Font.PLAIN, 14));
		btn.add(okBtn);
			okBtn.addActionListener(this);
			okBtn.setMnemonic('O');
			okBtn.setFont(new Font("Montserrat", Font.PLAIN, 14));
		btn.add(exitBtn);
			exitBtn.addActionListener(this);
			exitBtn.setMnemonic('U');
			exitBtn.setFont(new Font("Montserrat", Font.PLAIN, 14));
		btn.add(memberBtn);
			memberBtn.addActionListener(this);
			memberBtn.setMnemonic('M');
			memberBtn.setFont(new Font("Montserrat", Font.PLAIN, 14));
		add(btn);
		
		setVisible(true);
	}
	@Override
	public void actionPerformed(ActionEvent a) {
	    try {
	        String emotionPick = emotionTxt.getText();

	        if (a.getSource() == clearBtn) {
	        	emotionTxt.setText("");
	            emotionLevelTxt.setText("");
	            emotionTxt.requestFocus();
	            
	        }
	        else if (a.getSource() == exitBtn) {
	            System.exit(0);
	        }
	        else if (a.getSource() == memberBtn) {
	            new frame5();
	            setVisible(false);
	        }
	        else if(a.getSource() == okBtn) {
	            int levelPick = Integer.parseInt(emotionLevelTxt.getText());

	            if (levelPick == 1) {
	                frame2 fr2 = new frame2(emotionPick, levelPick);
	                fr2.gifFrame = new frame6(fr2);
	                setVisible(false);
	            } else if (levelPick == 2) {
	                frame3 fr3 = new frame3(emotionPick, levelPick);
	                fr3.gifFrame = new frame7(fr3);
	                setVisible(false);
	            } else if (levelPick == 3) {
	                frame4 fr4 = new frame4(emotionPick, levelPick);
	                fr4.gifFrame = new frame8(fr4);
	                setVisible(false);
	            } else {
	                JOptionPane.showMessageDialog(null, "Error: Pumili lamang sa lebel na 1-3!");
	            }
	        }
	    } catch (NumberFormatException e) {
	        JOptionPane.showMessageDialog(null, "Error" + e.getMessage());
	    }
	}
}