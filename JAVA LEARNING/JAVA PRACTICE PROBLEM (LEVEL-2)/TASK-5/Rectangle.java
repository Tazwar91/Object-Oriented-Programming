public class Rectangle
{
	private double length;
	private double width;
	
public void setInfo ( double length, double width)
{
	this.length=length;
	this.width=width;
}

public void getInfo ()
{
	System.out.println("LENGTH OF RECTANGLE: " + length);
	System.out.println("WIDTH OF RECTANGLE: " + width);
}

public double perimeter ()
{
	return 2*(length+width);
}

public double diagonal ()
{
	return Math.sqrt(length*length+width*width);
}
}