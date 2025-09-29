public class Rectangle
{
	private double length;
	private double width;
	private double area;
	
public void setInfo ( double length , double width )
{
	this.length=length;
	this.width=width;
}

public void getInfo ()
{
	System.out.println(length);
	System.out.println(width);
}

public void Area ()
{
	System.out.println(0.5*length*width);
}

}

