public class Student 
{
	private String name;
	private String id;
	private String list[] = new String [5];
	
public Student( String name, String id, String list[])
{
	this.name=name;
	this.id=id;
	
for ( int i=0;i<5;i++)
 {
	this.list[i]=list[i];
 }
}

public void getInfo()
{
	System.out.println(name);
	System.out.println(id);
	
	System.out.println ("Enrolled courses are: ");
	for (int i=0;i<5;i++)
	{
		if(list[i]!=null)
		{
			System.out.println(list[i]);
		}
	}
}

public void courseDrop (String crs)
	{	
		boolean flag=false;
			for ( int i=0;i<5;i++ )
			{
		if (list[i]==crs)
			{
			flag=true;
			list[i]=null;
			}
			}
		if(flag==true)
		{
			System.out.println(crs + " Course Drop Successfully.");
		}
		else
		{
			System.out.println(crs + " Course not in the List.");
		}
	}
			
public void courseAdd (String crs)
{	
		boolean flag=false;
		for ( int i=0;i<5;i++ )
		{
		if (list[i]==null)
			{
			flag=true;
			list[i]=crs;
			}
		}
		if(flag==true)
		{
			System.out.println(crs + " Course Added Successfully.");
		}
		else
		{
			System.out.println(crs + " Course level exceeded.");
		}
}	
}