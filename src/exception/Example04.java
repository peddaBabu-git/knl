package exception;

public class Example04 {

	public static void main(String[] args) {
		try 
		{
			System.out.println("111 Raja_bhai");
			System.out.println("222 Raja_bhai");
			System.out.println("333 im a developer");
		}
		catch(ArithmeticException e) 
		{
			System.out.println("handle the code..");
		}
		System.out.println(2/0);
		
	}
}
