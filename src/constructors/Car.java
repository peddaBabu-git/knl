package constructors;

public class Car {
	public String brand;
	public String model;
	public int year;
	public String color;
	public Double speed;
	

	public static void main(String[] args) {
		Car c1=new Car("KIA","B2-k",2025,"black",1800.0);
		c1.accelerate(20);
		c1.brake(80);
		c1.display();
	}
	
	public Car(String brand,String model,int year,String color,Double speed) {
		this.brand=brand;
		this.model=model;
		this.year=year;
		this.color=color;
		this.speed=speed;
		
	}
	public void accelerate(int increment) {
		System.out.println("speed of the car is increment from "+ speed +" to "+(speed+increment));
		speed=speed+increment;
	}
	public void brake(int decrement) {
		System.out.println("speed of car reduced from "+ speed +" to "+(speed-decrement));
		speed=speed-decrement;
	}
	public void display() {
		System.out.println("brand :"+brand);
		System.out.println("model :"+model);
		System.out.println("year :"+year);
		System.out.println("color :"+color);
		System.out.println("speed :"+speed);
	}

}
