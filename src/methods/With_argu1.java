package methods;

public class With_argu1 {

	public static void main(String[] args) {
		System.out.println("main print");
		add(10,20);
		sqrt(100);
		System.out.println("main end");
	}
	
	public static void add(double a,double b)
	{
		System.out.println("sum of values: "+(a+b));
	}
	public static void sqrt(double c)
	{
		System.out.println("square root value:"+(Math.sqrt(c)));
	}

}
