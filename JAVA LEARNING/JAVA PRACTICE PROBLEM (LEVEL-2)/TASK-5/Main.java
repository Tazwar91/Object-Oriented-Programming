public class Main
{
	public static void main ( String [] args)
	{
		Rectangle obj = new Rectangle();
		obj.setInfo (20,30);
		obj.getInfo ();
		System.out.println("PERIMETER OF THE RECTANGLE: "+ obj.perimeter() );
		System.out.println("DIAGONAL OF THE RECTANGLE: "+ obj.diagonal() );
	}
}