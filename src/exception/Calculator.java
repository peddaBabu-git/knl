package exception;

public class Calculator {

	public static void main(String[] args) {
		try
		{
		int ans=DividedByZeroException.divide(10, 0);
		System.out.println(ans);
		}
		catch(Exception e) {
			System.out.println("Can't divided by zero");
		}
	}
}

class DividedByZeroException extends RuntimeException{
	
	public DividedByZeroException(String dis)
	{
		super(dis);
	}
	
	public static int divide(int a,int b) throws DividedByZeroException{
		if(b==0)
		{
			throw new DividedByZeroException("Cannot divided by zero");
		}
		else
		{
			System.out.print("Division : ");
			return a/b;
		}
		
	}
}