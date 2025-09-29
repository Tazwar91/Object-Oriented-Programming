public class Main
{

	public static void main(String []args)
	{
		String arr[]=new String[]{"OOP1","English","Math","IP","DS"};
		
		Course obj = new Course("Allen","22-23323-2",arr);
		obj.get_Value();
		obj.courseDrop("Math");
		obj.courseDrop("Bangla");
		obj.courseAdd("Bangla");
		obj.courseAdd("Islam");
	}
}