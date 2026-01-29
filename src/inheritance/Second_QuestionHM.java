package inheritance;

public class Second_QuestionHM {

	public static void main(String[] args) {
		Car c1=new Car("Banglore","B2-k",2025,1800000,5,"diesel",false);
		c1.displaydetils();
		System.out.println();
		c1.start();
		c1.openroof();
		c1.drive();
		c1.stop();
		System.out.println();
		Motorcycle m1=new Motorcycle("Hyderabad","MSD-20",2024,10000,"NO",500);
		m1.displaydetils();
		System.out.println();
		m1.start();
		m1.dowheelie();
		m1.popWheelie();
		m1.stop();
	}
}

class Vehicle{
	public String make;
	public String model;
	public int year;
	public double price;
	
	public Vehicle(String make,String model,int year,double price) {
		this.make=make;
		this.model=model;
		this.year=year;
		this.price=price;
	}
	public void start() {
		System.out.println("Happy journey start the vechicle...!");
	}
	public void stop() {
		System.out.println("Stop the journey...! completed journey...!");
	}
	public void displaydetils() {
		System.out.println("Make : "+make);
		System.out.println("Model : "+model);
		System.out.println("Year : "+year);
		System.out.println("Price : "+price);
	}
}

class Car extends Vehicle{
	public int numdoors;
	public String fueltype;
	public boolean isconvertable;
	
	public Car(String make,String model,int year,double price,int numdoors,String fueltype,boolean isconvertable) {
		super(make,model,year,price);
		this.numdoors=numdoors;
		this.fueltype=fueltype;
		this.isconvertable=isconvertable;
	}
	public void openroof() {
		System.out.println("Open the car roof...!!");
	}
	public void drive() {
		System.out.println("Owner is driving the car...!!");
	}
	public void displaydetils() {
		super.displaydetils();
		System.out.println("Numdoors : "+numdoors);
		System.out.println("Fueltype : "+fueltype);
		System.out.println("isconvertable : "+isconvertable);
	}
}

class Motorcycle extends Vehicle{
	public String hasSidecar;
	public int engineCapacity;
	
	public Motorcycle(String make,String model,int year,double price,String hasSidecar,int engineCapacity) {
		super(make,model,year,price);
		this.hasSidecar=hasSidecar;
		this.engineCapacity=engineCapacity;
	}
	
	public void dowheelie() {
		System.out.println("Motorcycle has been doWheelie");
	}
	public void popWheelie() {
		System.out.println("motorcycle has been popWheelie");
	}
	public void displaydetils() {
		super.displaydetils();
		System.out.println("hasSidecar : "+hasSidecar);
		System.out.println("engineCapacity : "+engineCapacity);
		
	}
}