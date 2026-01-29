package methods;

public class Non_static_meth1 {

	public static void main(String[]args) {
		System.out.println("main start");
		
		Non_static_meth1 ns=new Non_static_meth1();
		ns.product(10,5);
		sum(100,20);
		System.out.println("main end");
		
		//System.out.println(ns);
	}
	public static void sum(int a,int b) {
		
		System.out.println("sum value is : "+(a-b));
	}
	public void product(int a,int b) {
		
		System.out.println("product value is : "+(a*b));
	}

}
