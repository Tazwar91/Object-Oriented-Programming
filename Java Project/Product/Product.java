public class Product
{
	private String name;
	private String productID;
	private double price;
	
	public void setinfo(String name, String productID, double price)
	{
		this.name= name;
		this.productID=productID;
		this.price=price;
	}
	public void getinfo()
	{
		System.out.println(name);
		System.out.println(productID);
		System.out.println(price);
	}
}