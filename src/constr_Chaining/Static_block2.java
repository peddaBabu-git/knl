package constr_Chaining;

public class Static_block2 {

	public static void main(String[] args) {
		
		A a=new A();
		System.out.println("iam main method...!");
	}
	static
	{
		System.out.println("static block..1");
	}
	
}
class A{
	
	static
	{
	System.out.println("static block..2");	
	}
	
}
