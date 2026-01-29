package type_casting;

public class Down_casting1 {

	public static void main(String[] args) {
		
		A1 ob1=(A1)new B1();		//up casting
		ob1.run();
		//ob1.walk();
		B1 ob2=(B1)ob1; 	//down casting
		ob2.run();
		ob2.walk();
		
	}
}
class A1{
	
	public int x=10;
	public void run() {
		System.out.println("Run fast...!!");
	}
	
}
class B1 extends A1{
	
	public int y=20;
	public void walk() {
		System.out.println("Walk fast..!!");
	}
	
}
