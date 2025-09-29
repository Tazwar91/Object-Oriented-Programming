import javax.swing.*;    
import java.awt.event.*;
import javax.swing.ImageIcon;
import javax.imageio.*;
import java.awt.*;
import java.io.FileWriter;
import java.io.IOException;
  
public class LogIn extends JFrame implements ActionListener {  

	JButton b,b1;
	final JLabel label,l1,l2;
	final JTextField text;
	final JPasswordField value;
	JFrame f;
	
    LogIn() { 
	
    f=new JFrame("LogIn Screen");
    
     label = new JLabel();            
     label.setBounds(20,150, 200,50); 
	 
	 l1=new JLabel("Username:");    
     l1.setBounds(220,60, 80,30); 
	 
     l2=new JLabel("Password:");    
     l2.setBounds(220,100, 80,30);
	 
	 text = new JTextField();  
     text.setBounds(290,60, 100,30);
	 text.setBorder(null);
	 
     value = new JPasswordField();   
     value.setBounds(290,100, 100,30);   
    
	 b = new JButton("Login");  
	 b.setBounds(220,170, 80,30);
     b.addActionListener(this);
	 
	 b1 = new JButton("SignUp");  
	 b1.setBounds(310,170, 80,30);
     b1.addActionListener(this);
	 b1.setBackground(Color.CYAN);
	 
	ImageIcon ImageIcon = new ImageIcon("logo.png");
    Image Image = ImageIcon.getImage();
    f.setIconImage(Image);
	
	JLabel Background;
	ImageIcon img = new ImageIcon("background.png");
	Background = new JLabel ("",img,JLabel.CENTER);
	Background.setBounds(0,0,600,300);
	
	 
     f.add(value); 
	 f.add(l1); 
	 f.add(label); 
	 f.add(l2); 
	 f.add(b); 
	 f.add(b1);
	 f.add(text);
	 f.add(Background);

	 
	 f.setSize(600,300);    
	 f.setLayout(null);    
	 f.setVisible(true);
	 f.setLocationRelativeTo(null);
     f.setDefaultCloseOperation(EXIT_ON_CLOSE);	 
}  

 	public void actionPerformed(ActionEvent e) {
        if(e.getSource() == b)
		{
			String data = "Username " + text.getText();  
            data += ", Password: " + new String(value.getPassword());   
            label.setText(data);
			
		try{
        FileWriter fw=new FileWriter("pass.txt");
		
        for (int i = 0; i < data.length(); i++){
            fw.write(data.charAt(i));
		}

        fw.close();
		JOptionPane.showMessageDialog(null, "Your id an pass is saved");
		}catch (Exception ex) {}
			
		}
		else if (e.getSource() == b1)
		{   
            JOptionPane.showMessageDialog(null, "Next GUI");
			f.setVisible(false);
			new ContactUs();
		}
    }
} 