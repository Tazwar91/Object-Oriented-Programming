import java.util.Scanner;
public class ClockDemo
{
public static void main(String []args)
{
	Scanner input = new Scanner(System.in);
	int s1 = input.nextInt();
	Clock firstClock=new Clock(s1);
	for(int i=1; i<=10; i++)
	{
		firstClock.tick();
		firstClock.tostring();
	}
	int h = input.nextInt();
	int m = input.nextInt();
	int s = input.nextInt();
	Clock secondClock=new Clock(h,m,s);
	for(int i=1; i<=10; i++)
	{
		secondClock.tick();
		secondClock.tostring();
	}
	firstClock.addClock(secondClock);
	firstClock.tostring();
	secondClock.tostring();
	Clock thirdClock;
	thirdClock= firstClock.subtractClock(secondClock);
}
}