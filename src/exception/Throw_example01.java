package exception;

import java.io.FileNotFoundException;		//example of try catch finally

public class Throw_example01 {

	public static void main(String[] args) {
		try 
		{
			System.out.println("Outer try block-01...");
			//System.out.println("2 statement...");
				try 
				{
					System.out.println("inner try block...");
					//System.out.println(4/0);
				}
				catch(ArithmeticException e) 
				{
					System.out.println("Inner catch block...");
				}
			System.out.println(5/0);
			//System.out.println("5 statement...");
		}
		catch(Exception e)
		{
			System.out.println("Outer catch block...");
		}
		finally
		{
			System.out.println("Outer finally block...");
		}
		
	}
}
