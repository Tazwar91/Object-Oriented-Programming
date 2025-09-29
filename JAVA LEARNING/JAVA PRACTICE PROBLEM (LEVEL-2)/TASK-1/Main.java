public class Main
{
	public static void main ( String[] args )
	{
		String arr[]=new String[]{"OOP1","English","Math","IP","DS"};
		
		Student obj = new Student("Allen","22-23323-2",arr);
		obj.getInfo();
		obj.courseDrop("Math");
		obj.getInfo();
		obj.courseDrop("Bangla");
		obj.getInfo();
		obj.courseAdd("Bangla");
		obj.getInfo();
		obj.courseAdd("Islam");
	}
}