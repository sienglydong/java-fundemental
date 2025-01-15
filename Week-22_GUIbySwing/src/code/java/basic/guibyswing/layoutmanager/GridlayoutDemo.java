package code.java.basic.guibyswing.layoutmanager;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JFrame;

public class GridlayoutDemo {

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
		JButton btn6 =new JButton("Button6");
		JButton btn7 =new JButton("Button7");
		JButton btn8 =new JButton("Button8");
		
		frame.setLayout(new GridLayout(4, 2));
		
		frame.add(btn1);
		frame.add(btn2);
		frame.add(btn3);
		frame.add(btn4);
		frame.add(btn5);
		frame.add(btn6);
		frame.add(btn7);
		frame.add(btn8);
		
		
		
		frame.setVisible(true);

	}

}
