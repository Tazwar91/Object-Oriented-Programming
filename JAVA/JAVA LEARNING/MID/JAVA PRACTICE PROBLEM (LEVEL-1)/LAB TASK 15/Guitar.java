public class Guitar
{
	private String brand;
	private String model;
	private int number_of_strings;
	
public void setInfo ( String brand , String model , int number_of_strings )
{
	this.brand=brand;
	this.model=model;
	this.number_of_strings=number_of_strings;
}

public void getInfo ()
{
	System.out.println( brand ) ;
	System.out.println( model ) ;
	System.out.println( number_of_strings ) ;
}
}