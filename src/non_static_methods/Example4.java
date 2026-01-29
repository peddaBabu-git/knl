package non_static_methods;

public class Example4 {

		public static int a=100;
		public int b=200;
	public static void main(String[] args) {
		
		Example4 e1=new Example4();
		Example4 e2=new Example4();
		
		System.out.println(a);
		System.out.println(e1.b);
		e1.b=400;
		System.out.println(e1.b);
		System.out.println(e2.b);
		
		e2.b=500;
		System.out.println(e2.b);
		
		e1.a=222;
		
		System.out.println(a);
		System.out.println(e1.a);
		System.out.println(e2.a);
		
	}

}
