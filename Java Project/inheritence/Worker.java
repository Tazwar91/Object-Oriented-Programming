public class Worker extends Human
{
	private String wID;
	private double sal;
	private double wh;
	
	public Worker(String name, String phn, String add,String wID, double sal , double wh)
	{
		super (name,phn,add);
		this.wID=wID;
		this.sal=sal;
		this.wh=wh;
	}
	
	public void setInfo_2(String wID, double sal, double wh)
	{
		this.wID=wID;
		this.sal=sal;
		this.wh=wh;
	}
	public void getInfo_2()
	{
		System.out.println(wID+" "+sal+" "+wh);
	}
}