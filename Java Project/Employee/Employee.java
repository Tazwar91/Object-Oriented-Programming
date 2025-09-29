public class Employee
{
	private String name;
	private String id;
	private double salary;
	
	public void setinfo ( String name, String id, double salary )
	
	{
		this.name= name;
		this.id=id;
		this.salary=salary;
		
	}
	
	public void getinfo()
	{
		System.out.println(name);
		System.out.println(id);
		System.out.println(salary);
	}
}