package inner_class;

//class Engine{				//by using class
//	private int horsepower;
//	
//	public Engine(int hp) {
//		this.horsepower=hp;
//	}
//	void run() {
//		System.out.println("Engine starting at "+horsepower+" HP ");
//	}
//	
//}
//
//public class Car {
//	private String model;
//	private Engine engine;
//	
//	public Car(String model, int hp) {
//		this.model=model;
//		this.engine=new Engine(hp);
//	}
//	public void start() {
//		engine.run();
//	}
//	
//	public static void main(String[] args) {
//		Car c1=new Car("tesla",120);
//		c1.start();
//
//	}
//}



class Engine{
	private int carno;								//own
	private String model;
	
	public Engine(int carno, String model) {
		this.carno=carno;
		this.model=model;
	}
	void run() {
		System.out.println(" Start the "+carno+" "+model+" car...");
	}
}

class Car{
	private int hp;
	private int caryear;
	private Engine engineobj;
	
	public Car(int hp, int caryear, int carno,String model) {
		this.hp=hp;
		this.caryear=caryear;
		this.engineobj=new Engine(carno, model);		//engine class object creation
	}
	public void start() {
		engineobj.run();								//obj ref to call
	}
	public static void main(String[] args) {
		Car c1=new Car(400, 4, 1234,"Kia");
		c1.start();
	}
	
	
}































