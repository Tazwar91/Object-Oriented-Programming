public class Person
{
private String name;
private int age;

public Person(String name,int age)
{
	this.name=name;
	this.age=age;
}
public void setInfo(String name,int age)
{
	this.name=name;
	this.age=age;
}
public String getName()
{
	return name;
}
public int getage()
{
	return age;
}
public void showInfo_1()
{
	System.out.println(name+" "+age);
}
}