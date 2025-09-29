import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Complaints extends JFrame 
{
	private Container c;
	private JTextArea ta;
	private Font f,f2;
	private JScrollPane srl;
	private ImageIcon img;
	private JLabel image;
	private JLabel lineLabel;
	
	
	Complaints()
	{
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setBounds(280,120,700,450);
		this.setLayout(null);
		this.setTitle("Complaints");
		this.setResizable(false);
		
		initcomp();
		
	}
	
	
	
	
	public void initcomp()
	
	{
		
	c=this.getContentPane();
	c.setLayout(null);
	f = new Font("Times New Roman",Font.BOLD,18);
	f2=new Font("Goudy Old Style",Font.BOLD,20);
	
	lineLabel = new JLabel();
	lineLabel.setBounds(180,40,280,30);
	lineLabel.setText("Tell Us About Your Complaints");
	lineLabel.setFont(f2);
	c.add(lineLabel);
	
	ta = new JTextArea();
	ta.setBounds(135,80,400,250);
	ta.setForeground(Color.BLACK);
	ta.setBackground(Color.PINK);
	ta.setLineWrap(true);
	ta.setWrapStyleWord(true);
	ta.setFont(f);
	c.add(ta);
	
	srl = new JScrollPane (ta,JScrollPane.VERTICAL_SCROLLBAR_ALWAYS,JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
	srl.setBounds(135,80,400,250);
	c.add(srl);
	

	ImageIcon img = new ImageIcon("lame.png");
	image = new JLabel ("",img,JLabel.CENTER);
	image.setBounds(0,0,700,450);	
	c.add(image);
	
	
	}
	
	public static void main (String [] args)
	{
		Complaints frame = new Complaints();
		frame.setVisible(true);
	}
}