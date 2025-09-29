public class Dog 
{
   private String breedname;
	private String name;
	private int age;
	
	public void setinfo(String breedname, String name, int age)
	{
		this.breedname= breedname;
		this.name=name;
		this.age=age;
	}
	public void getinfo()
	{
		System.out.println(breedname);
		System.out.println(name);
		System.out.println(age);
	}
}