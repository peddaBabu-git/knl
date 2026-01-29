package constructors;

public class Book_main {

	public static void main(String[] args) {
		Book b1=new Book("Annty_arupulu_ankul_merupulu","Raju_bhai",250.0);
		b1.details();
		System.out.println();
		b1.issuebook();
		b1.turncurrentpage();
		b1.bookmarkpage();
		b1.returnbook();
		
		
			
	}

}
class Book {
	public String bookname;
	public String authname;
	public double bookprice;
	
	public Book(String bookname,String authname,double bookprice) {
		this.bookname=bookname;
		this.authname=authname;
		this.bookprice=bookprice;
	}
	public void issuebook() {
		System.out.println("Book named "+bookname+" is issued..!!");
		System.out.println("Happy reading...!!");
	}
	public void turncurrentpage() {
		System.out.println("turnned current page...!!");
		System.out.println("Happy reading..!!");
	}
	public void bookmarkpage() {
		System.out.println("this page is bookmarked...!!");
		System.out.println("Turn the page..!!");
	}
	public void returnbook() {
		System.out.println("book name "+bookname+" retuned safely...!!");
		System.out.println("------Thank You------");
	}
	public void details() {
		System.out.println("Book Name : "+bookname);
		System.out.println("Author Name : "+authname);
		System.out.println("Book Price : "+bookprice);
	}
	
}