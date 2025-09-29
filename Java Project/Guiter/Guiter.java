public class Guiter
{
	private String brand;
	private String model;
	private int number_of_strings;
	
	public void setinfo(String brand,String model,int number_of_strings)
	{
		this.brand=brand;
		this.model=model;
		this.number_of_strings=number_of_strings;
	}
	public void getinfo()
	{
		System.out.println(brand);
		System.out.println(model);
		System.out.println(number_of_strings);
	}
}