package constructors;

public class LibraryBook_main {

	public static void main(String[] args) {
		Librarybook l1=new Librarybook("APJ abdhul kalam","raja_bhai","123KING","Publisher",350,false);
			
			l1.issuedBook();
			l1.returnbook();
			l1.display();
	}

}
class Librarybook{
	public String title;
	public String author;
	public String ISBN;
	public String publisher;
	public double price;
	public boolean isissued;
	
	public Librarybook(String title,String author,String ISBN,String publisher,double price,boolean isissued) {
		this.title=title;
		this.author=author;
		this.ISBN=ISBN;
		this.publisher=publisher;
		this.price=price;
		this.isissued=isissued;
		
	}
	public void issuedBook() {
		System.out.println(title +" book is issued...!!");
		isissued=true;
		System.out.println(" Happy reading...!!");
		System.out.println();
	}
	public void returnbook() {
		System.out.println(title+" book is returned..!!");
		System.out.println("Thanks for safe return...!!");
		System.out.println();
	}
	public void display() {
		System.out.println("Title : "+title);
		System.out.println("Author : "+author);
		System.out.println("ISBN : "+ISBN);
		System.out.println("Publisher : "+publisher);
		System.out.println("Price : "+price);
		System.out.println("Isissued : "+isissued);
		System.out.println();
		
	}
}
