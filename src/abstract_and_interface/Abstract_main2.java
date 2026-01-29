package abstract_and_interface;

public class Abstract_main2 {

	public static void main(String[] args) {
		Car c1=new Car("Ap123x", 300.0, 6);
		Bus b1=new Bus("Ap0023", 200.0, 50);
		c1.start();
		c1.acceleration(80.0);
		c1.stop();
		c1.getvechicleinfo();
		System.out.println();
		b1.start();
		b1.acceleration(50);
		b1.stop();

	}
}

abstract class Transportation{
	protected String vechicleid;
	protected double speed;
	
	public Transportation(String vechicleid, double speed) {
		this.vechicleid=vechicleid;
		this.speed=speed;
	}
	
	public abstract void start();
	
	public abstract void stop();
	
	public void acceleration(double increment) {
		speed=speed+increment;
		System.out.println("Increases speed by "+increment+"...!!");
	}
	
	public String getvechicleinfo() {
		System.out.println(speed);
		System.out.println(vechicleid);
		return vechicleid; 
	}
}

class  Car extends Transportation{
	private int numofdoors;
	
	public Car(String vechicleid, double speed, int numofdoors) {
		super(vechicleid, speed);
		this.numofdoors=numofdoors;
	}
	
	public void start() {
		System.out.println("Car "+vechicleid+" is Starting...!!");
	}
	
	public void stop() {
		System.out.println("Car "+vechicleid+" is stop...!!");
	}
	
	public int getnumofdoors() {
		return numofdoors;
	}
}

class Bus extends Transportation{
	
	private int seatingcap;
	
	public Bus(String vechicleid, double speed, int seatingcap) {
		super(vechicleid,speed);
		this.seatingcap=seatingcap;
	}
	
	public void start() {
		System.out.println("Bus "+vechicleid+" is starting...!!");
	}
	
	public void stop() {
		System.out.println("Bus "+vechicleid+" is stop...!!");
	}
	
	public int getseatingcap() {
		return seatingcap;
	}
}

















