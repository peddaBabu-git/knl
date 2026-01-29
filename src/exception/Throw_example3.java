package exception;

public class Throw_example3 {

	public static void main(String[] args) {		//by using throw key word..
		
		try 
		{
			throw new ArithmeticException("/ King Kobra");	//printing this o/p
		}
		catch(NullPointerException e) {
			System.out.println("Handle...");
		}
	}
	
//	public static void walk()
//	{
//		System.out.println(4/0);
//	}

}
