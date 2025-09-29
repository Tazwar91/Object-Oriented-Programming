public class Car
{
	private String maker;
	private String model;
	private int year;
	private int speed;
	
public Car ( String maker, String model,int year)
{
	this.maker=maker;
	this.model=model;
	this.year=year;
}

public void getInfo()
{
	System.out.println(maker);
	System.out.println(model);
	System.out.println(year);
}

public void carStart( int speed)
{
	this.speed=speed;
	System.out.println("CAR STARTED");

}

public void carStop()
{
	this.speed=0;
	System.out.println("CAR STOPPED");
}

public int currentSpeed()
{
	return speed;
}
}

