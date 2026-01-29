package inner_class;

public class Car01 {		//by using the innerf class
	
	private String model;
	private Engine01 engobj;
	
	public Car01(String model,int hp) {
		this.model=model;
		this.engobj=new Engine01(hp);			//constructor creates a engine obj
	}
	public void start() {
		System.out.println("Start the "+model+" car...!!");
		engobj.run();
	}
	
	//inner class
	class Engine01{
		private int horsepower;
		
		public Engine01(int hp) {
			this.horsepower=hp;
		}
		public void run() {
			System.out.println("Car horse power is raised : "+horsepower);
		}
	}
	
	public static void main(String[] args) {
		Car01 c1=new Car01("KIA", 250);
		c1.start();
	}
}
