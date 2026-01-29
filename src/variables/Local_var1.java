package variables;

public class Local_var1 {

	public static void main(String[] args) {
		System.out.println("main start");
		method1();
		method2();
		System.out.println("main end");
	}
	public static void method1() {
		String s1="raja";
		String s2=" bhai";
		System.out.println("name is : "+(s1+s2));
		
	}
	public static void method2() {
		int s1=20;
		int s2=55;
		int s3=s1+s2;
		System.out.println("name is : "+(s3));
	}

}
