public class Main
{
	public static void main ( String [] args)
	{
		Car obj=new Car ("AUDI","R8",2017);
		obj.getInfo();
		obj.carStart(55);
		System.out.println ( "CURRENT SPEED :" + obj.currentSpeed());
		obj.carStop();
		System.out.println ( "CURRENT SPEED :" + obj.currentSpeed());
	}
}