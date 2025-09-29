public class BankAccount
{
	private String name;
	private String accountnumber;
	private double balance;
	
	public void setinfo(String name, String accountnumber, double balance)
	{
		this. name = name;
		this. accountnumber= accountnumber;
		this. balance= balance;
		
	}
	public void getinfo()
	{
		System.out.println(name);
		System.out.println(accountnumber);
		System.out.println(balance);
	}
}