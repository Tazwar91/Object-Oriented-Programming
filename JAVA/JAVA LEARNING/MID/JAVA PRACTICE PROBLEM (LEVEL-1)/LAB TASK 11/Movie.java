public class Movie 
{
	private String title;
	private int year;
	private String director;
	
public void setInfo ( String title, int year, String director )
{
		this.title=title;
		this.year=year;
		this.director=director;
}

public void getInfo ()
{
	System.out.println(title);
	System.out.println(year);
	System.out.println(director);
}

}


	