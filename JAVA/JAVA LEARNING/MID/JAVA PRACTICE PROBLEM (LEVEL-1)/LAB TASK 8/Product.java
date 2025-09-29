public class Product 
{
	private String product_name;
	private int product_id;
	private double product_price;
	
public void setInfo ( String product_name,int product_id,double product_price)
{
	this.product_name=product_name;
	this.product_id=product_id;
	this.product_price=product_price;
}

public void getInfo ()
{
	System.out.println (product_name);
	System.out.println (product_id);
	System.out.println (product_price);
}
}

	