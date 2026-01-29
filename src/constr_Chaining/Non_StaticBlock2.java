package constr_Chaining;

public class Non_StaticBlock2 {
	
	public Non_StaticBlock2() {
		System.out.println("main construtor..!!");
	}

	public static void main(String[] args) {
		System.out.println("main method..!!");
		Non_StaticBlock2 n1=new Non_StaticBlock2();
		Non_StaticBlock2 n2=new Non_StaticBlock2();
		//Non_StaticBlock2 n3=new Non_StaticBlock2();
	}
	
	static
	{
		System.out.println("static block..1");
	}

	{
		System.out.println("Non-static block..1");
	}
	static
	{
		System.out.println("static block..2");
	}
	{
		System.out.println("Non-static block..2");
	}
}
