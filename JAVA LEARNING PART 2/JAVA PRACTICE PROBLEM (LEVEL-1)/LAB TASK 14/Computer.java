public class Computer 
{
	private String brand;
	private String model;
	private String processor_type;
	
public void setInfo ( String brand, String model, String processor_type)
{
	this.brand=brand;
	this.model=model;
	this.processor_type=processor_type;

}

public void getInfo()
{
	System.out.println ( brand );
	System.out.println ( model );
	System.out.println ( processor_type );
}
}

	