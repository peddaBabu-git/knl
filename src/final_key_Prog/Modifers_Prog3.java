package final_key_Prog;

public class Modifers_Prog3 {

	public static void main(String[] args) {
		
		Car1 c1=new Car1("Tesla","Fz-k",2025,4,"electrycity");
		c1.start();
		c1.stop();
		c1.showcardetail();
		c1.drive();
		
	}
}

class Vehicle1{
	public String brand;
	protected String model;
	private int year;
	public final int max_speed=200;
	
	public Vehicle1(String brand,String model,int year) {
		this.brand=brand;
		this.model=model;
		this.year=year;
	}
	public void start() {
		System.out.println("Vechicle is started..!!");
	}
	protected void stop() {
		System.out.println("Vechicle is stoped..!!");
	}
	public final void showmaxspeed() {
		System.out.println("Max_speed : "+max_speed);
		System.out.println("Year : "+year);
	}
	
}

class Car1 extends Vehicle1 {
	private int numofdoors;
	public String fueltype;
	
	public Car1(String brand,String model,int year,int numofdoors,String fueltype) {
		super(brand,model,year);
		this.numofdoors=numofdoors;
		this.fueltype=fueltype;
	}
	public void showcardetail() {
		super.showmaxspeed();
		System.out.println("Brand : "+brand);
		System.out.println("Model : "+model);
//		System.out.println("Year : "+year);
		System.out.println("Num of Doors : "+numofdoors);
		System.out.println("Fuel type : "+fueltype);
		
	}
	public void drive() {
		System.out.println("Driving car...!!");
	}
	
}














