public class Employee
{
	private String name;
	private String id;
	private double salary;
	private double raise;
	private boolean flag;
	
public Employee( String name, String id, double salary)
{
	this.name=name;
	this.id=id;
	this.salary=salary;	
}

public void getInfo ()
{
	System.out.println (name);
	System.out.println (id);
	System.out.println (salary);
}

public void requestRaise(double raise)
{
	this.raise=raise;
}

public void raisePermission( boolean flag )
{
	this.flag=flag;
}

public void salary()
{
	if (flag==true)
	{
		System.out.println("YOUR SALARY RAISE REQUEST HAS BEEN ACCEPTED");
		salary+=raise;
		System.out.println("YOUR SALARY RIGHT NOW: " +salary);
	}
	
	else
	{
		System.out.println("YOUR SALARY RAISE REQUEST HAS BEEN DECLINED");
	}
	
}
}
		


