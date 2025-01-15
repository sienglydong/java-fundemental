package code.java.basic.guibyswing.layoutmanager;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JFrame;

public class FlowlayoutDemo {

	public static void main(String[] args) {
		JFrame frame = new JFrame();
		frame.setSize(400, 400);
		frame.setLocationRelativeTo(null);		
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		JButton btn1 =new JButton("Button1");
		JButton btn2 =new JButton("Button2");
		JButton btn3 =new JButton("Button3");
		JButton btn4 =new JButton("Button4");
		JButton btn5 =new JButton("Button5");
		
		frame.setLayout(new FlowLayout());
		
		frame.add(btn1);
		frame.add(btn2);
		frame.add(btn3);
		frame.add(btn4);
		frame.add(btn5);
		
		
		
		frame.setVisible(true);

	}

}
