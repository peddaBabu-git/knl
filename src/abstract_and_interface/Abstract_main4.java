package abstract_and_interface;

public class Abstract_main4 {

	public static void main(String[] args) {
		Vechicle v2=VehicleFactory.getVechicle();
		v2.engine();
		
	}
}

interface Vechicle{
		 void engine();
}

class Car1 implements Vechicle{
	
	public void engine() {
		System.out.println("Car engine it is working...!!");
	}
	
}

class Bike implements Vechicle{
	
	public void engine() {
		System.out.println("Bike engine it is working...!!");
	}
	
}

class VehicleFactory{			//helper class
	
	public static Vechicle getVechicle() {
		Vechicle v1=new Car1();
		Vechicle v2=new Bike();
		return v2;
	}
	
}