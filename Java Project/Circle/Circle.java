public class Circle
{
	private String  name;
	private String id;
	private String department;
	private float cgpa;
	
	public void setinfo( String name, String id, String department,float cgpa)
	{
		this.name=name;
		this.id=id;
		this.department=department;
		this.cgpa=cgpa;
	}
	public void getinfo()
	{
		System.out.println(name);
		System.out.println(id);
		System.out.println(department);
		System.out.println(cgpa);
	}
	
}
	