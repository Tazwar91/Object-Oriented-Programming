public class Circle
{
	private double radius;
	
public void setInfo( double radius )
{
	this.radius=radius;
}
public void getInfo ()
{
	System.out.println(radius);
}
public void circumference ()
{
	System.out.println(2*3.1416*radius);
}
public void area ()
{
	System.out.println(3.1416*radius*radius);
}

}