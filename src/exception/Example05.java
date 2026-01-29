package exception;

public class Example05 {

	public static void main(String[] args) {
		try 
		{
			System.out.println(4/0);
		}
		catch(ArithmeticException e)
		{
//			e.printStackTrace();
//			System.out.println(e);
			System.out.println(e.getMessage());
		}

	}
}
