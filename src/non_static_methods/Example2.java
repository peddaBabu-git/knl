package non_static_methods;

public class Example2 {
		
	public static int k=20;
				int l=50;
	public static void main(String[] args) {
		System.out.println("main start");
		sum(10,20);
		
		Example2 e2=new Example2();
		
		e2.product(10,55);
		
		System.out.println("length is : "+e2.l);
		System.out.println("k value is : "+k);
		
		System.out.println("main end");
	}
	public static void sum(int a,int b) {
		System.out.println("sum of value : "+(a+b));
	}
	public void product(int a,int b) {
		System.out.println("product of value : "+(a*b));
		
	}
	
	

}
