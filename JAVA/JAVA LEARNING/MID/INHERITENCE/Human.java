public class Human
{
	private String name;
	private String phone;
	private String address;
	
public Human ( String name, String phone, String address)
{
	this.name=name;
	this.phone=phone;
	this.address=address;
}

public void setInfoH( String name, String phone, String address)
{
	this.name=name;
	this.phone=phone;
	this.address=address;
}

public void getInfoH ()
{
	System.out.println(name);
	System.out.println(phone);
	System.out.println(address);
}
}
	


