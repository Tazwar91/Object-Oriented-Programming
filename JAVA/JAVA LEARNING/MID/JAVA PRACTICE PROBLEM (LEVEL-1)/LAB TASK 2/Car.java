public class Car
{
	private String maker;
	private String model;
	private int year;
	
	public void setInfo(String maker,String model,int year)
	{
		this.maker=maker;
		this.model=model;
		this.year=year;
	}
	
	public void getInfo ()
	{
		System.out.println(maker);
		System.out.println(model);
		System.out.println(year);
	}
}
