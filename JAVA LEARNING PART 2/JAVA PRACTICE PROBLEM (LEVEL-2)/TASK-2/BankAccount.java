public class BankAccount 
{
	private String name;
	private int accNum;
	private double balance;
	
public void setInfo ( String name, int accNum,double balance)
{
	this.name=name;
	this.accNum=accNum;
	this.balance=balance;
}

public void getInfo()
{
	System.out.println(name);
	System.out.println(accNum);
	System.out.println(balance);
}

public double deposit ( double amount)
{
	balance+=amount;
	return balance;
}

public double withdraw ( double amount )
{
	if (balance>amount)
	{
		balance-= amount ;
	}
	else 
	{
		System.out.println( "You do not have sufficient balance Broski " );
	}
	
	return balance;
}
}

	