import java.util.Scanner;
public class ClockDemo
{
	public static void main ( String [] args )
	{	
		System.out.println("ENTER YOUR TIME: ");
		Scanner inputTime = new Scanner (System.in);
		int s1 = inputTime.nextInt();
		
		Clock firstClock = new Clock (s1);
		
		for( int i=1; i<=10;i++)
		{
			firstClock.tick();
			firstClock.tostring();
		}	
		
			System.out.println("ENTER HOUR,MINUTE,SECOND CONSECUTIVELY: ");
			int hour = inputTime.nextInt();
			int minute = inputTime.nextInt();
			int second = inputTime.nextInt();
			
		Clock secondClock = new Clock ( hour,minute,second);
		
		for( int i=1; i<=10;i++)
		{
			secondClock.tick();
			secondClock.tostring();
		}
		
		firstClock.addClock(secondClock);
		firstClock.tostring();
		secondClock.tostring();
		
		Clock thirdClock=firstClock.subtractClock(secondClock);
	}
}
		
		