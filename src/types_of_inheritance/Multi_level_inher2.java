package types_of_inheritance;

public class Multi_level_inher2 {

	public static void main(String[] args) {
		
		ElectricCar e1=new ElectricCar("KIA",4,"B-2K",20000);
		e1.Fullinfo();
	}
}
class Vehicle{
	public String make;
	
	public Vehicle(String make) {
		this.make=make;
	}
	public void displaymake() {
		System.out.println("Make : "+make);
	}
}
class LandVehicle extends Vehicle{
	public int wheels;
	
	public LandVehicle(String make,int wheels) {
		super(make);
		this.wheels=wheels;
	}
	public void displaywheels() {
		
		System.out.println("Wheels : "+wheels);
	}
}
class Car extends LandVehicle{
	public String model;
	
	public Car(String make,int wheels,String model) {
		super(make,wheels);
		this.model=model;
	}
	public void displaymodel() {
		System.out.println("Model : "+model);
	}
}
class ElectricCar extends Car{
	public double batteryCapacity;
	
	public ElectricCar(String make,int wheels,String model,double batteryCapacity) {
		super(make,wheels,model);
		this.batteryCapacity=batteryCapacity;
	}
	public void displayBatteryCap() {
		System.out.println("Battery Capacity : "+batteryCapacity+" KWh");
	}
	public void Fullinfo() {
		displaymake();
		displaywheels();
		displaymodel();
		displayBatteryCap();
	}
}
