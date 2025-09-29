public class Dog 
{
	private String breed;
	private String name ;
	private int age;
	
public void setInfo ( String breed, String name, int age )
{ 
	this.breed=breed;
	this.name=name;
	this.age=age;
}

public void getInfo ()
{
	System.out.println(breed);
	System.out.println(name);
	System.out.println(age);
}
}

