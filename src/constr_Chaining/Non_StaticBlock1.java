package constr_Chaining;

public class Non_StaticBlock1 {

	public static void main(String[] args) {
		
		B b=new B();
		System.out.println("main method...!!");
		Non_StaticBlock1 n1=new Non_StaticBlock1();
		

	}
	static
	{
		System.out.println("static block..1");
	}

	{
		System.out.println("Non-static block..1");
	}
}
class B{
	
	static
	{
		System.out.println("static block..2");
	}
	
	{
		System.out.println("Non-static block..2");
	}
}
