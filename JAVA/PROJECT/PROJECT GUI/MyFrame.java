import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.ImageIcon;
import javax.imageio.*;

class MyFrame extends JFrame implements ActionListener {


private JPasswordField pf;
private JLabel label;
private Container c;
private JLabel title;
private JLabel name;
private JTextField tname;
private JLabel mno;
private JTextField tmno;
private JLabel gender;
private JRadioButton male;
private JRadioButton female;
private ButtonGroup gengp;
private JLabel dob;
private JComboBox date;
private JComboBox month;
private JComboBox year;
private JLabel add;
private JTextArea tadd;
private JCheckBox term;
private JButton sub;
private JButton reset;
private JTextArea tout;
private JLabel res;
private JTextArea resadd;

private String dates[]
		= { "1", "2", "3", "4", "5",
			"6", "7", "8", "9", "10",
			"11", "12", "13", "14", "15",
			"16", "17", "18", "19", "20",
			"21", "22", "23", "24", "25",
			"26", "27", "28", "29", "30",
			"31" };
private String months[]
		= { "Jan", "feb", "Mar", "Apr",
			"May", "Jun", "July", "Aug",
			"Sup", "Oct", "Nov", "Dec" };
private String years[]
		= { "1995", "1996", "1997", "1998",
			"1999", "2000", "2001", "2002",
			"2003", "2004", "2005", "2006",
			"2007", "2008", "2009", "2010",
			"2011", "2012", "2013", "2014",
			"2015", "2016", "2017", "2018",
			"2019" };


public MyFrame()
	{
		setTitle("Sign Up");
		setBounds(280,120,700,450);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setResizable(false);

		c = getContentPane();
		c.setLayout(null);
		
		title = new JLabel("Create An Account");
		title.setFont(new Font("Goudy Old Style", Font.BOLD, 30));
		title.setSize(300, 45 );
		title.setLocation(240, 10);
		c.add(title);

		name = new JLabel("Name :");
		name.setFont(new Font("Times New Roman", Font.BOLD, 20));
		name.setSize(100, 20);
		name.setLocation(50,60);
		name.setForeground(Color.black);
		c.add(name);
				
		tname = new JTextField();
		tname.setFont(new Font("Times New Roman", Font.BOLD, 15));
		tname.setSize(190, 20);
		tname.setLocation(120,60);
		tname.setBackground(Color.white);
		tname.setForeground(Color.black);
		c.add(tname);
		
		label=new JLabel("Password: ");
		label.setFont(new Font("Times New Roman", Font.BOLD, 20));
		label.setSize(100, 20);
		label.setLocation(25,90);
		label.setForeground(Color.black);
		c.add(label);
		
		pf=new JPasswordField();
		pf.setFont(new Font("Times New Roman", Font.BOLD, 20));
		pf.setSize(190, 20);
		pf.setLocation(120,90);
		pf.setForeground(Color.black);
		c.add(pf);


		mno = new JLabel("Mobile :");
		mno.setFont(new Font("Times New Roman", Font.BOLD, 20));
		mno.setSize(100, 20);
		mno.setLocation(40,120);
		c.add(mno);

		tmno = new JTextField();
		tmno.setFont(new Font("Times New Roman", Font.BOLD, 15));
		tmno.setSize(150, 20);
		tmno.setLocation(120, 120);
		c.add(tmno);

		gender = new JLabel("Gender :");
		gender.setFont(new Font("Times New Roman", Font.BOLD, 20));
		gender.setSize(100, 20);
		gender.setLocation(40, 150);
		c.add(gender);

		male = new JRadioButton("Male");
		male.setFont(new Font("Times New Roman", Font.BOLD, 15));
		male.setSelected(true);
		male.setSize(75, 20);
		male.setLocation(120, 150);
		c.add(male);

		female = new JRadioButton("Female");
		female.setFont(new Font("Times New Roman", Font.BOLD, 15));
		female.setSelected(false);
		female.setSize(80, 20);
		female.setLocation(200, 150);
		c.add(female);

		gengp = new ButtonGroup();
		gengp.add(male);
		gengp.add(female);

		dob = new JLabel("DOB :");
		dob.setFont(new Font("Times New Roman", Font.BOLD, 20));
		dob.setSize(100, 20);
		dob.setLocation(40, 180);
		c.add(dob);

		date = new JComboBox(dates);
		date.setFont(new Font("Times New Roman", Font.BOLD, 15));
		date.setSize(50, 20);
		date.setLocation(120, 180);
		c.add(date);

		month = new JComboBox(months);
		month.setFont(new Font("Times New Roman", Font.BOLD, 15));
		month.setSize(60, 20);
		month.setLocation(170, 180);
		c.add(month);

		year = new JComboBox(years);
		year.setFont(new Font("Times New Roman", Font.BOLD, 15));
		year.setSize(60, 20);
		year.setLocation(230, 180);
		c.add(year);

		add = new JLabel("Address :");
		add.setFont(new Font("Times New Roman", Font.BOLD, 20));
		add.setSize(100, 20);
		add.setLocation(30, 210);
		c.add(add);

		tadd = new JTextArea();
		tadd.setFont(new Font("Times New Roman", Font.BOLD, 15));
		tadd.setSize(200, 75);
		tadd.setLocation(120, 210);
		tadd.setLineWrap(true);
		tadd.setWrapStyleWord(true);
		c.add(tadd);

		term = new JCheckBox("Accept Terms And Conditions.");
		term.setFont(new Font("Times New Roman", Font.BOLD, 15));
		term.setSize(250, 20);
		term.setLocation(60,300);
		c.add(term);

		sub = new JButton("Submit");
		sub.setFont(new Font("Times New Roman", Font.BOLD, 15));
		sub.setSize(100, 20);
		sub.setLocation(100,330);
		sub.addActionListener(this);
		c.add(sub);

		reset = new JButton("Reset");
		reset.setFont(new Font("Times New Roman", Font.BOLD, 15));
		reset.setSize(100, 20);
		reset.setLocation(200,330);
		reset.addActionListener(this);
		c.add(reset);

		tout = new JTextArea();
		tout.setFont(new Font("Times New Roman", Font.BOLD, 20));
		tout.setSize(300,200);
		tout.setLocation(350,100);
		tout.setLineWrap(true);
		tout.setWrapStyleWord(true);
		tout.setEditable(false);
		tout.setBackground(Color.PINK);
		c.add(tout);

		res = new JLabel("");
		res.setFont(new Font("Times New Roman", Font.BOLD, 20));
		res.setSize(500, 25);
		res.setLocation(40,360);
		c.add(res);

		resadd = new JTextArea();
		resadd.setFont(new Font("Times New Roman", Font.BOLD, 15));
		resadd.setSize(200, 75);
		resadd.setLocation(580, 175);
		resadd.setLineWrap(true);
		resadd.setVisible(false);
		c.add(resadd);

		setVisible(true);
		
		//backgroundpart
		
		ImageIcon img = new ImageIcon("hold.png");
		JLabel background;
		background = new JLabel("",img,JLabel.CENTER);
		background.setBounds(0,0,700,450);
		c.add(background);
		
	
		
		
	}

public void actionPerformed(ActionEvent e)
	{
		if (e.getSource() == sub) {
			if (term.isSelected()) {
				String data1;
				String data
					= "Name : "
					+ tname.getText() + "\n"
					+ "Mobile : "
					+ tmno.getText() + "\n";
				if (male.isSelected())
					data1 = "Gender : Male"
							+ "\n";
				else
					data1 = "Gender : Female"
							+ "\n";
				String data2
					= "DOB : "
					+ (String)date.getSelectedItem()
					+ "/" + (String)month.getSelectedItem()
					+ "/" + (String)year.getSelectedItem()
					+ "\n";

				String data3 = "Address : " + tadd.getText();
				tout.setText(data + data1 + data2 + data3);
				tout.setEditable(false);
				res.setText("Registration Successfully..");
			}
			else {
				tout.setText("");
				resadd.setText("");
				res.setText("Please accept the"
							+ " terms & conditions..");
			}
		}

		else if (e.getSource() == reset) {
			String def = "";
			tname.setText(def);
			tadd.setText(def);
			tmno.setText(def);
			res.setText(def);
			tout.setText(def);
			term.setSelected(false);
			date.setSelectedIndex(0);
			month.setSelectedIndex(0);
			year.setSelectedIndex(0);
			resadd.setText(def);
		}
	}
}