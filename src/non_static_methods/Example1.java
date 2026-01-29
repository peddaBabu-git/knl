package non_static_methods;


public class Example1 {

		public static void main(String[]args) {
			System.out.println("main start");
			
			Example1 ns=new Example1();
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



