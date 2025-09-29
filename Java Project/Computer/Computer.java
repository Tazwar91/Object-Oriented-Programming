public class Computer
{
	private String brand_name;
	private String model_name;
	private String processor_type;
	
	public void setinfo(String brand_name,  String model_name, String processor_type)
	{
		this.brand_name=brand_name;
		this.model_name=model_name;
		this.processor_type=processor_type;
	}
	public void getinfo()
	{
		System.out.println(brand_name);
		System.out.println(model_name);
		System.out.println(processor_type);
	}
}
	