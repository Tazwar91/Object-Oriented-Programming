public class Student extends Human
{
	private String sID;
	private int crd;
	private double cgpa;
	
	public Student(String name, String phn, String add,String sID, int crd, double cgpa)
	{
		super (name,phn,add);
		this.sID=sID;
		this.crd=crd;
		this.cgpa=cgpa;
	}
	
	public void setInfo_1(String sID, int crd, double cgpa)
	{
		this.sID=sID;
		this.crd=crd;
		this.cgpa=cgpa;
	}
	public void getInfo_1()
	{
		System.out.println(sID+" "+crd+" "+cgpa);
	}
}