public class Student extends Person
{
	private double CGPA;
	public Student(String name,int age,double CGPA)
	{
		super (name,age);
		this.CGPA=CGPA;
		
	}
	public void setInfo_1(int age,double CGPA)
	{
		
		this.CGPA=CGPA;
	}
	public double getInfo(double CGPA)
	{
		
		return CGPA;
	}
	public void showInfo_2()
	{
		System.out.println(CGPA);
	}
	}
