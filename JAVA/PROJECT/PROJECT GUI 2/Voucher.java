import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Voucher extends JFrame 
{
	private Container c;
	private JLabel bioLabel,totalLabel,gasLabel,waterLabel,lineLabel,tbillLabel,quotes;
	private JTextField tf,gf,wf,gt;
	private Font f1,f2,f3;
	private JButton saveButton,clearButton;
	private ImageIcon img;
	private JLabel image;
	
	
	Voucher()
	{
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setBounds(280,120,700,450);
		this.setLayout(null);
		this.setTitle("VOUCHER");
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
	
	bioLabel = new JLabel();
	bioLabel.setBounds(50,30,120,30);
	bioLabel.setText("BIOTECH-1 :");
	bioLabel.setFont(f1);
	c.add(bioLabel);
	
	totalLabel = new JLabel();
	totalLabel.setBounds(170,30,120,30);
	totalLabel.setText("Total Rent :");
	totalLabel.setFont(f2);
	c.add(totalLabel);
	
	gasLabel = new JLabel();
	gasLabel.setBounds(170,80,120,30);
	gasLabel.setText("Gas Rent  :");
	gasLabel.setFont(f2);
	c.add(gasLabel);
	
	waterLabel = new JLabel();
	waterLabel.setBounds(170,130,120,30);
	waterLabel.setText("Water Rent :");
	waterLabel.setFont(f2);
	c.add(waterLabel);
	
	lineLabel = new JLabel();
	lineLabel.setBounds(140,150,300,30);
	lineLabel.setText(".............................................................................");
	lineLabel.setFont(f2);
	c.add(lineLabel);
	
	tbillLabel = new JLabel();
	tbillLabel.setBounds(160,180,120,30);
	tbillLabel.setText("Grand Total :");
	tbillLabel.setFont(f2);
	c.add(tbillLabel);
	
	quotes = new JLabel();
	quotes.setBounds(60,330,300,30);
	quotes.setText("**Save Money,Get Voucher**");
	quotes.setFont(f1);
	c.add(quotes);
	
	tf = new JTextField();
	tf.setBounds(280,30,120,30);
	c.add(tf);
	
	gf = new JTextField();
	gf.setBounds(280,80,120,30);
	c.add(gf);
	
	wf = new JTextField();
	wf.setBounds(280,130,120,30);
	c.add(wf);
	
	gt = new JTextField();
	gt.setBounds(280,180,120,30);
	c.add(gt);
	
	saveButton = new JButton ("Save Voucher");
	saveButton.setBounds(200,220,180,30);
	saveButton.setFont(f1);
	c.add(saveButton);
	
	ImageIcon img = new ImageIcon("lab.png");
	image = new JLabel ("",img,JLabel.CENTER);
	image.setBounds(0,0,700,450);	
	c.add(image);
	}
	
	
	public static void main (String [] args)
	{
		Voucher frame = new Voucher();
		frame.setVisible(true);
	}
}