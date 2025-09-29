public class Ractangle
{
	private double length;
	private double width;
	private double Area;
	
	public void setinfo(double length, double width)
	{
		this.length = length;
		this.width = width;
	}
	public void getinfo()
	{
		System.out.println(length);
		System.out.println(width);
	}
	public void Area ()
	{
		System.out.println(0.5*length*width);
	}
}
		