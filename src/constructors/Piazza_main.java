package constructors;

public class Piazza_main {

	public static void main(String[] args) {
		Pizza p1=new Pizza(8,"Chicken pizza",300.0,"Medium","Narestit Chicken center");
		Pizza p2=new Pizza(6,"veg pizza",250.0,"Small","Nareshit veg hotel");
			p1.displayresult();
			p1.orderpizza();
			p1.eatpieces(4);
			p1.parcel();
			System.out.println();
			System.out.println();
			
			p2.displayresult();
			p2.orderpizza();
			p2.eatpieces(3);
			p2.parcel();
		
	}
	
}
class Pizza{
	public static String brand="Raja_bhai";
	public int pieces;
	public String pizzaname;
	public double price;
	public String size;
	public String address;
	
	public Pizza(int pieces,String pizzaname,double price,String size,String address) {
		this.pieces=pieces;
		this.pizzaname=pizzaname;
		this.price=price;
		this.size=size;
		this.address=address;
	}
	public void orderpizza() {
		System.out.println("your "+pizzaname+" is orderd successfully");
		System.out.println("Enjoy on this time in your family");
	}
	public void eatpieces(int n) {
		pieces=pieces-n;
		System.out.println("remaining of pieces : "+pieces);
		
	}
	public void parcel() {
		System.out.println("your order is on way");
		System.out.println("-------Thanks for visiting...!-------");
		System.out.println("-------Visit again...!-------");
	}
	 public void displayresult() {
		 System.out.println("Pizzaname : "+pizzaname);
		 System.out.println("Brand : "+brand);
		 System.out.println("Pieces : "+pieces);
		 System.out.println("Size : "+size);
		 System.out.println("Price : "+price);
		 System.out.println("Address : "+address);
		 System.out.println();
	 }
	
}
