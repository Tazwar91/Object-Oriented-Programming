public class Book
{
	private String title;
	private String author;
	private int isbnnum;
	
public void setInfo( String title , String author , int isbnnum )
{
	this.title=title;
	this.author=author;
	this.isbnnum=isbnnum;
}

public void getInfo ()
{
	System.out.println(title);
	System.out.println(author);
	System.out.println(isbnnum);
}

}


	