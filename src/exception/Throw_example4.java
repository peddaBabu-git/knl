package exception;

public class Throw_example4 {			//extends RuntimeException{ 		//43 line this

//	static ArithmeticException e=new ArithmeticException();
//	
//	public static void main(String[] args) {
//			throw e;
//			
//	}
	
	//   &
	
//	static NullPointerException e=new NullPointerException();
//	public static void main(String[] args) {
//		throw e;
//	}

	//		&
	
	
//	public static void main(String[] args) {
//		System.out.println(4/0);
//		System.out.println("hello");
//	}
	
	// &
	
//	public static void main(String[] args) {		//compile time error
//		throw new ArithmeticException();
//		System.out.println("Hello...");
//	}
	
	//	&
	
//	public static void main(String[] args)
//	{
//		throw new Throw_example4();		//compile time error
//	}
	
	//  &
	
//	public static void main(String[] args) {	//it is exception
//		throw new Throw_example4();
//	}
	
	//		& 

	public static void main(String[] args) {
		try 
		{
			Thread.sleep(5000);
		}
		catch(InterruptedException e) 
		{
			System.out.println("Hello");
		}
	}
}













