package type_casting;

public class Up_casting1 {

	public static void main(String[] args) {
		A ob1=(A)new B();
		ob1.run();
		//ob1.walk();   sub class properties is hidden...
		//System.out.println(ob1.y);
	}
	
}
class A{
	
	public int x=10;
	public void run() {
		System.out.println("Run fast...!!");
	}
	
}
class B extends A{
	
	public int y=20;
	public void walk() {
		System.out.println("Walk fast..!!");
	}
}