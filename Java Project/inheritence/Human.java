public class Human
{
	private String name;
	private String phn;
	private String add;
	
	public Human(String name, String phn, String add)
	{
		this.name=name;
		this.phn=phn;
		this.add=add;
	}
	
	public void setInfo(String name, String phn, String add)
	{
		this.name=name;
		this.phn=phn;
		this.add=add;
	}
	public void getInfo()
	{
		System.out.println(name+" "+phn+" "+add);
	}
}