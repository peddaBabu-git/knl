package class_object;

public class A1 {
	public int x=20;
	public static void main(String[] args) {
		A1 ob1=new A1();
		System.out.println(ob1.x);
		ob1.walk();
	
		B1 ob2=new B1();
		System.out.println(ob2.y);
		ob2.run();
		
		C1 ob3=new C1();
		System.out.println(ob3.z);
		ob3.jump();
		
	}
	public void walk() {
		System.out.println("man is walking");
	}
}
class B1{
	public int y=40;
	public void run() {
		System.out.println("man running");
	}
}
class C1{
	public int z=60;
	public void jump() {
		System.out.println("man jumping");
	}
}
