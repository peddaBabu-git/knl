package variables;

public class Gobal_var1 {
	
	public static int a=55;
	
	public static void main(String[] args) {
		System.out.println("main start");
		System.out.println(a);
		m1();
		m2();
		System.out.println("main end");
		
	}
	public static void m1() {
		System.out.println(a);
	}
	public static void m2() {
		System.out.println(a);
	}

}
