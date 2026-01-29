package abstract_and_interface;

public class Library_Test {

	public static void main(String[] args) {
		Book b1=new Book("222k5a", "King_down", 2025, "ApJ abdul_kalam..!!", 250);
		Book b2=new Book("222k5a", "Kin_kohli", 2000, "Pedda_raju", 300);
		
		b1.setnumofpages(450);
		//b1.setauthor("Bhayiiii....!!!");
			b1.displayDetails();
			b1.updateTitle("Aunty_arupulu...!!");
			b1.displayDetails();
			b1.setnumofpages(550);
			b1.displayDetails();
			

	}
}

abstract class LibraryItem{
	protected String id;
	protected String title;
	protected int yearpublished;
	
	public LibraryItem(String id, String title, int yearpublished) {
		this.id=id;
		this.title=title;
		this.yearpublished=yearpublished;
	}
	
	abstract void displayDetails();
	
	public void updateTitle(String newtitle) {
		title=newtitle;
		System.out.println("Title is updating...!!");
	}
	
}

class Book extends LibraryItem{
	private String author;
	private int numofpages;
	
	public Book(String id, String title, int yearpublished,String author,int numofpages) {
		super(id,title,yearpublished);
		this.author=author;
		this.numofpages=numofpages;
	}

	public void displayDetails() {
		System.out.println("Id : "+id);
		System.out.println("Title : "+title);
		System.out.println("YearPublisher : "+yearpublished);
		System.out.println("Author : "+author);
		System.out.println("NumOfPages : "+getnumofpages());
		System.out.println();
	}
	
	public int getnumofpages() {
		return numofpages;
	}
	
	public void setnumofpages(int pages) {
		numofpages=pages;
	}
	
//	public String getauthor() {
//		return author;
//	}
//	public void setauthor(String newauthor) {
//		author=newauthor;
//	}
}




















