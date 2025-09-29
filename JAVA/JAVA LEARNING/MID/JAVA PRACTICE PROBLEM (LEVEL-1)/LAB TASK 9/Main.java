public class Main
{
	public static void main ( String [] args )
	{
	Circle obj = new Circle ();
	System.out.println("Enter radius: ");
	obj.setInfo(5);
	obj.getInfo();
	System.out.println("Circumference: ");
	obj.circumference();
	System.out.println("Area: ");
	obj.area();
	}
}