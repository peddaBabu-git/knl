package non_static_methods;

public class Example6 {
		
	public static int x=100;
		public int y=150;
	public static void main(String[] args) {
		Example6 e1=new Example6();
		Example6 e2=new Example6();
		
		e1.y=200;
		System.out.println(e1.y);
		System.out.println(e2.y);
		System.out.println(e1.x);
		e1.x=88;
		System.out.println(x);
		
		e2.x=200;
		System.out.println(x);
		
	}
	public static void m1() {
		System.out.println("execute m1 method");
	}
	public void m2() {
		
		System.out.println(x);
		System.out.println(y);
	}
	

}
