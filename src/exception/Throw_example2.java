package exception;

public class Throw_example2 {

	public static void main(String[] args) {
	try
	{
		System.out.println("hello");
		//System.exit(0);					//break the executing...final block also not printing...
		System.out.println("hio bhai");
	}
	catch(Exception e) {
		System.out.println("handled..");
	}
	finally
	{
		System.out.println("Im finally...");
	}
System.out.println("byeeee");
	}
}
