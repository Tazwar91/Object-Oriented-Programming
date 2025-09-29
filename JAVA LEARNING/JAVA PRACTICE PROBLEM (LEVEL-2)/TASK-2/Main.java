public class Main 
{
	public static void main ( String [] args )
		{
			BankAccount obj = new BankAccount ();
			obj.setInfo ("Monim Tazwar" , 6251420 , 8200.50 );
			obj.getInfo();
			obj.deposit(500);
			obj.getInfo();
			obj.withdraw(9000);
			obj.getInfo();
		}
}
			