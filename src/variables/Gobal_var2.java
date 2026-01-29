package variables;

public class Gobal_var2 {

	public static int x=20;
	static int y=22;

public static void main(String[] args) {
	System.out.println("main start");
	System.out.println("value is : "+x);
	method1();
	method2();
	
	System.out.println("main end");
	
	System.out.println("y value is :"+y);
}

public static void method1() {
	System.out.println("m1 accesed variable");
	System.out.println(x);
}
public static void method2() {
	System.out.println("m2 accesed variable");
	System.out.println(x);
	
}

}
