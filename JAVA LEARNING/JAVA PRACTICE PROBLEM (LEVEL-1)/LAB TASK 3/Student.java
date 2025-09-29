public class Student 
{
	private String name;
	private String id;
	private double gpa;
	
public void setInfo ( String name , String id , double gpa )
{
	this.name=name;
	this.id=id;
	this.gpa=gpa;
}

public void getInfo ()
{
		System.out.println(name);
		System.out.println(id);
		System.out.println(gpa);
}

}