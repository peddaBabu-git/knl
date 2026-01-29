package methods;

public class method2 {

	public static void main(String[] args) {
		
		System.out.println(getpi());
		double pi=getpi();
		System.out.println(pi);

		if(pi==3.1416)
		{
			System.out.println("true");
		}
		else
		{
			System.out.println("false");
		}
	}
	public static double getpi()
	{
		return 3.1416;
	}

}
