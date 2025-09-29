public class GradStudent extends Student
{
	private double workingHrs;
	private double bonus;
	
	public GradStudent(String name,int age,double CGPA,double workingHrs,double bonus)
	{
		super (name,age,CGPA);
		this.workingHrs=workingHrs;
		this.bonus=bonus;
		
		
	}
	public void setInfo_2(double workingHrs,double bonus)
	{
		
		this.workingHrs=workingHrs;
		this.bonus=bonus;
		
		
	}
	
	public void getInfo()
	{
		System.out.println(workingHrs+" "+bonus);
		
		
	}
	public double tippedcal(double workingHrs,double bonus)
	{
		return workingHrs*8.5+bonus;
	}
	
}