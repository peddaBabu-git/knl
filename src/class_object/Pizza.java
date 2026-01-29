package class_object;					//own developed a prog

public class Pizza {
	public static String brand="Dominas";
	public int pieces;
	public String pizzaname;
	public Double price;
	public String address;
	
public void oderedpizza() {
	System.out.println("your ordered a pizza :"+pizzaname);
	System.out.println("pizza brand is :"+brand);
	System.out.println("enjoy your pizza ");
}
public void eatpieces() {
	System.out.println("cost of your pizza :"+price);
	System.out.println(" all pices :"+pieces);
	
}
public void parcel() {
	System.out.println("parcel option is also their");
	System.out.println("thank for coming...!");
}
	

	public static void main(String[] args) {
		Pizza p1=new Pizza();
		Pizza p2=new Pizza();
		Pizza p3=new Pizza();
		p1.pieces=6;
		p1.pizzaname="Chicken pizza";
		p1.price=250.0;
		p1.address="Ammerpet Raja hotels";
		
		p2.pieces=8;
		p2.pizzaname="veg pizza";
		p2.price=300.0;
		p2.address="Hyd ammerpet";
		
		p3.pieces=10;
		p3.pizzaname="pandi pizza";
		p3.price=100.0;
		p3.address="Hyd full famous";
		
//		System.out.println(p1.pizzaname);
//		System.out.println(p1.price);
//		System.out.println(p1.pieces);
//		System.out.println(brand);
//		System.out.println(p1.address);
		p1.oderedpizza();
		p1.eatpieces();
		p1.parcel();
		System.out.println();
		
		p2.oderedpizza();
		p2.eatpieces();
		p2.parcel();
		System.out.println();
		
		p3.oderedpizza();
		p3.eatpieces();
		p3.parcel();

	}

}
