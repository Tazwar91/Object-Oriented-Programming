public class BankAccount 
{
	private String name;
	private int AccNum;
	private double balance;
	
public void setInfo ( String name , int AccNum , double balance )
{
	this.name=name;
	this.AccNum=AccNum;
	this.balance=balance;
}

public void getInfo ()
{
	System.out.println( name );
	System.out.println( AccNum );
	System.out.println( balance );
}
}
