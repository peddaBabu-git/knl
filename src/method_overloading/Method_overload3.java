package method_overloading;

public class Method_overload3 {

	public static void main(String[] args) {
		method1("raju",22);
		method1(11,12);

	}
	public static void method1(String a,int b) {
		System.out.println("variable data is : "+(a+" "+b));
	}

	public static void method1(String a,String b) {
		System.out.println("sum of data : "+(a+b));
	}
	public static void method1(double a,double b) {
		System.out.println("sum of value is : "+(a+b));
	}
}
