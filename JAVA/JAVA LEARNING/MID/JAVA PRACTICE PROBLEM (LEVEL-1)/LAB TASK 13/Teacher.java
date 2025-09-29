public class Teacher
{
	private String name;
	private String subject;
	private int year;
	
public void setInfo( String name , String subject , int year )
{
	this.name=name;
	this.subject=subject;
	this.year=year;
}

public void getInfo ()
{
	System.out.println(name);
	System.out.println(subject);
	System.out.println(year);
}
}
