public class Main
{
	public static void main ( String [] args )
	{
		Employee obj = new Employee ("MONIM TAZWAR","22-49399-3",12000);
		obj.getInfo();
		obj.requestRaise(10000);
		obj.raisePermission(true);
		obj.salary();
		System.out.println("  ");
		Employee obj1 = new Employee ("FARHAN SADIK","22-49380-3",10000);
		obj1.getInfo();
		obj1.requestRaise(15000);
		obj1.raisePermission(false);
		obj1.salary();
		
		
	}
}