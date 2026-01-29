package method_overloading;

public class Method_overload2 {

	public static void main(String[] args) {
		method(10,5.0);
		method(5,5);
		method(10.0,20.0);
	}
	public static void method(double x,double y) {
		System.out.println("sum of value is : "+(x+y));
	}

	public static void method(int x,double y) {
		System.out.println("product of value is : "+(x*y));
	}
}
