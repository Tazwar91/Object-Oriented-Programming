public class Course
{
	
	private String name;
    private String id;
    private String list[] = new String [5];
	
	public Course(String name, String id, String list[])
	{
		this.name=name;
		this.id = id;
		
		for (int i = 0; i<5; i++)
		{
			this.list[i]=list[i];
		}
	}
	
	public void get_Value()
	{
		System.out.println(name + " "+id);
		System.out.println("Enrolled Courses are: ");
		for (int i = 0; i<5; i++)
		{
			if(list[i]!=null){
			System.out.println(list[i]);}
		}
		
	}
	
	public void courseDrop(String crs)
	{
		boolean flag=false;
		for (int i = 0 ; i <5; i++)
		{
			if (list[i]==crs)
			{
				flag=true;
				list[i]=null;
				
			}
		}
		if (flag == true){
		System.out.println(crs+" Course Dropped successfully");}
		else
		{System.out.println(crs+ " Course Not in the list");}
	}
	
	public void courseAdd(String crs)
	{
		boolean flag=false;
		for (int i =0; i<5; i++)
		{
			if (list[i]==null)
			{
				flag=true;
				list[i]=crs;
			}
		}
		
		if(flag==true)
		{
			System.out.println(crs+" Course Added successfully");
		}
		else
		{
			System.out.println(crs+" Course limit exceeded");
		}
	}

}	