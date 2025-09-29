public class Worker extends Human
{
	private String Wid;
	private double salary;
	private int worktime;
	
	public Worker(String Wid, double salary,int worktime,String name, String phone, String address)
	{
		super(name,phone,address);
		this.Wid=Wid;
		this.salary=salary;
		this.worktime=worktime;
	}
	
	public void setInfoW(String Wid, double salary,int worktime)
	{
		this.Wid=Wid;
		this.salary=salary;
		this.worktime=worktime;
	}
	
	public void getInfoW()
{
	System.out.println(Wid);
	System.out.println(salary);
	System.out.println(worktime);
}
}