public class Clock
{
private int hours=0;
private int minutes=0;
private int seconds;

public Clock()
{
	hours=12;
	minutes=0;
	seconds=0;
}
public Clock(int hours, int minutes, int seconds)
{
	if(hours>0 && hours<24)
	{
	this.hours=hours;
	}
	if(minutes>0 && minutes<59)
	{
	this.minutes=minutes;
	}
	if(seconds>0 && seconds<59)
	{
	this.seconds=seconds;
	}
}
public Clock(int seconds)
{
	this.seconds=seconds;
	while(this.seconds>59 && hours<23)
	{
		minutes++;
		this.seconds-=60;
	}
	while(minutes>59 && hours<23)
	{
		hours++;
		minutes-=60;
	}
}
public void setClock(int seconds)
{
	this.seconds=seconds;
	while(seconds>59 && hours<23)
	{
		minutes++;
		this.seconds-=60;
	}
	while(minutes>59 && hours<23)
	{
		hours++;
		minutes-=60;
	}
}
public int getHours()
{
	return hours;
}
public int getMinutes()
{
	return minutes;
}
public int getSeconds()
{
	return seconds;
}
public void setHours(int hours)
{
	this.hours=hours;
}
public void setMinutes(int minutes)
{
	this.minutes=minutes;
}
public void setSeconds(int seconds)
{
	this.seconds=seconds;
}
public void tick()
{
	seconds++;
	if(seconds==60)
	{
		minutes++;
		seconds=0;
	}
	if(minutes==60)
	{
		hours++;
		minutes=0;
	}
}
public void addClock(Clock a)
{
	seconds+=a.seconds;
	minutes+=a.minutes;
	hours+=a.hours;
	if(seconds>=60)
	{
		minutes++;
		seconds-=60;
	}
	while(minutes>=60)
	{
		hours++;
		minutes-=60;
	}
}
public void tostring()
{
	setClock(seconds);
	System.out.println("("+hours+":"+minutes+":"+seconds+")");
}
public void tickDown()
{
	seconds--;
	if(seconds==-1)
	{
		minutes--;
		seconds=59;
	}
	if(minutes==-1)
	{
		hours--;
		minutes=59;
	}
}
public Clock subtractClock(Clock b)
{
	Clock obj=new Clock();
	if(b.seconds<seconds)
	{
		obj.seconds=b.seconds-seconds+60;
		minutes--;
	}
	if(b.seconds>seconds)
	{
		obj.seconds=seconds-b.seconds+60;
		minutes--;
	}
	if(b.minutes<minutes)
	{
		obj.minutes=b.minutes-minutes+60;
		hours--;
	}
	if(b.minutes>minutes)
	{
		obj.minutes=minutes-b.minutes+60;
		hours--;
	}
	if(b.hours>hours)
	{
		obj.hours=b.hours-hours;
	}
	if(b.hours<hours)
	{
		obj.hours=hours-b.hours;
	}
	System.out.println("("+obj.hours+":"+obj.minutes+":"+obj.seconds+")");
	return obj;
}
}