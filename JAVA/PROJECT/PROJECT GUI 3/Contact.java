import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Contact extends JFrame 
{
	private Container c;
	private ImageIcon img;
	private JLabel image;
	private JLabel name1,name2,name3,name4;
	private Font f1,f2,f3,f4;
	private JLabel tit;
	private JButton send;
	
	Contact()
	{
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setBounds(280,120,700,450);
		this.setLayout(null);
		this.setTitle("Contact Us");
		this.setResizable(false);
		
		initcomp();
		
	}
	
	public void initcomp()
	
	{
		
	c=this.getContentPane();
	c.setLayout(null);
	c.setBackground(Color.CYAN);
	
	f1=new Font("Times New Roman",Font.BOLD,20);
	f2=new Font("Goudy Old Style",Font.BOLD,20);
	f3=new Font("Goudy Old Style",Font.BOLD,20);
	f4=new Font("Goudy Old Style",Font.BOLD,30);
	
	
	tit = new JLabel();
	tit.setBounds(250,80,250,30);
	tit.setText("CONTACT US");
	tit.setFont(f4);
	c.add(tit);
	
	name1 = new JLabel();
	name1.setBounds(100,240,400,30);
	name1.setText("Monim Tazwar  :  01755010278");
	name1.setFont(f2);
	c.add(name1);
	
	name2 = new JLabel();
	name2.setBounds(100,280,400,30);
	name2.setText("K.M.Mazharul Haque  :  01787858202");
	name2.setFont(f2);
	c.add(name2);
	
	name3 = new JLabel();
	name3.setBounds(100,320,400,30);
	name3.setText("Farhan Sadik  :  01778918260");
	name3.setFont(f2);
	c.add(name3);
	
	name4 = new JLabel();
	name4.setBounds(100,360,400,30);
	name4.setText("Emon Safayet Rid  :  01909374118");
	name4.setFont(f2);
	c.add(name4);
	
	
	
	
	ImageIcon img = new ImageIcon("nam.png");
	image = new JLabel ("",img,JLabel.CENTER);
	image.setBounds(0,0,700,450);	
	c.add(image);
	

	}

	public static void main (String [] args)
	{
		Contact frame = new Contact();
		frame.setVisible(true);
	}
}