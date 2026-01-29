package non_static_methods;

public class Example3 {
		
	public static int k=25;
	public static double l=50;
		public int m=75;
		public int n=100;
		
	public static void main(String[] args) {
		
		System.out.println("main start");
		System.out.println("k value is : "+k);
		System.out.println("l value is : "+l);
		jump();
		
		Example3 e3=new Example3();
		System.out.println("m value is : "+e3.m);
		System.out.println("n value is : "+e3.n);
		e3.run();
		
		System.out.println("main end");

	}
	public static void jump() {
		System.out.println("man is jumping");
	}
	public void run() {
		System.out.println("man is running");
	}

}
