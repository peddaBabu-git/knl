package encapsulation;

public class Encapsu_prog_4 {

	public static void main(String[] args) {
		Product p1=new Product("223344","Apple",400,40);
		System.out.println("Product name : "+p1.getProductname());
		//System.out.println("Product Price : "+p1.getPrice());
		 p1.setPrice(350);
		 p1.setDiscount(45);
		 p1.applyDiscount();

	}
}

class Product{
	
	private String productid;
	private String productname;
	private double price;
	private double discount;
	
	public Product(String productid,String productname,double price,double discount) {
		this.productid=productid;
		this.productname=productname;
		this.price=price;
		this.discount=discount;
	}
	public String getProductid() {
		return productid;
	}
	public void setProductid(String productid) {
		this.productid=productid;
	}
	public String getProductname() {
		return productname;
	}
	public void setProductname(String productname) {
		this.productname=productname;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double Price) {
		if(Price>0)
		{
			price=Price;
			System.out.println("Price is : "+price);
		}
		else
		{
			System.out.println("Price is a negative...!!");
		}
	}
	public double getDiscount() {
		return discount;
	}
	public void setDiscount(double Discount) {
		if(Discount>0 || Discount<100)
		{
			this.discount=Discount;
			System.out.println("Discount price is : "+discount);
		}
		else
		{
			System.out.println("Invalid discount...!!   must be between 0 and 100..");
		}
	}
	public void applyDiscount() {
		if(discount>0)
		{
			double discountamount=price*(discount/100);
			price=price-discountamount;
			
			 
			System.out.println("Discount applied : "+discountamount+" %");
			System.out.println("Discount applied price : "+price);
		}
		else
		{
			System.out.println("No discount is apply...!!");
		}
	}
	
}













