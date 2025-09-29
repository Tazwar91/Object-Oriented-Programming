public class BankAccount
{
	private String name;
	private String account_number;
	private double balance;
	
	BankAccount(String name, String account_number,double balance)
	{
		this.name=name;
		this.account_number=account_number;
		this.balance=balance;
	}
	public void showinfo()
	{
		System.out.println("name: "+name);
		System.out.println("account_number: "+account_number );
		System.out.println("balance: "+balance);
		
	}
	public void deposit(double dept)
	{
		balance= balance+ dept;
		System.out.println("After deposite balance: "+balance);
		
	}
	public void withdraw(double wd)
	{
		balance= balance -wd;
		System.out.println("After Withdraw balance: "+balance);
	}
	
}