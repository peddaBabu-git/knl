package class_object;

public class A {
	
	public static int x=25;
	
	public static void walk() {
		System.out.println("man is walking");
	}
	
	public static void main(String[] args) {
		System.out.println(x);
		walk();
		System.out.println(B.y);
		B.run();
		System.out.println(C.z);
		C.jump();
	}
}
class B{
	
	public static int y=50;
	public static void run() {
		System.out.println("man is running");
	}
}
class C{
	public static int z=75;
	public static void jump() {
		System.out.println("man is jumping");
	}
	
}
