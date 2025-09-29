public class Student extends Human
{
	private String Sid;
	private int credit;
	private double cgpa;
	
public Student ( String Sid, int credit , double cgpa,String name, String phone, String address)
{
	super (name,phone,address);
	this.Sid=Sid;
	this.credit=credit;
	this.cgpa=cgpa;
}

public void setInfoS( String Sid, int credit , double cgpa)
{
	this.Sid=Sid;
	this.credit=credit;
	this.cgpa=cgpa;
}

public void getInfoS()
{
	System.out.println(Sid);
	System.out.println(credit);
	System.out.println(cgpa);
}
}