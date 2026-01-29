package type_casting;

public class Vechicle_main {

	public static void main(String[] args) {
		
//		Car c=new Car("Kia",5);
//		c.start();
		Vehicle v=(Vehicle) new Car("KIA",6);		//upcasting
		//v.opentrunk();
		v.start();
		Car c=(Car) v;			//downcasting
		c.opentrunk();
		//v.opentrunk();		//this is v is ref of supert class
		c.start();
		
	}
}

class Vehicle{
	
	public String modelname;
	
	public Vehicle(String modelname) {
		this.modelname=modelname;
	}
	
	public void start() {
		System.out.println("Vehicle "+modelname+" starting..!!");
	}
	
}

class Car extends Vehicle{
	
	public int seatcount;
	
	public Car(String modelname,int seatcount) {
		super(modelname);
		this.seatcount=seatcount;
	}
	
	public void start() {
		System.out.println("Car "+modelname+" with "+seatcount+" seats is starting...!!");
		
	}
	public void opentrunk() {
		System.out.println("Car "+modelname+" trunk opened..!!");
		
	}
	
}













