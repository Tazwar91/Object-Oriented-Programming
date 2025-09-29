public class Employee 
{
	private String name;
	private String Id ;
	private double salary;
	private boolean rase;
	private double bonus;
	
	public void setInfo(String name,String Id, double salary)
	{
		this.name=name;
		this.Id=Id;
		this.salary=salary;
		
	}
	
	public void getInfo()
	{
		System.out.println(name+" "+Id+" "+salary+"");
	}
	public void reqrase(double bonus)
	{
		this.bonus= bonus;
	}
	public void reqacceptance(boolean rase)
	{
		this.rase=rase;
	}
	
	
	public void increment()
	{  
	if(rase==true)
		
		{
			System.out.println(salary+bonus);
		}
		else
		{
			System.out.println(salary);
		}
	}
	
}
	