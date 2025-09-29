public class Phone 
{
	private String brand ;
	private String model;
	private int storage;
	

public void setInfo ( String brand , String model , int storage )
{
	this.brand=brand;
	this.model=model;
	this.storage=storage;
}

public void getInfo ()
{
	System.out.println(brand);
	System.out.println(model);
	System.out.println(storage);
}
}