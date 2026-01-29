package methods;

public class Method_arg2 {

	public static void main(String[] args) {
		volume(10,20,30);
		
		reverse(124);
		
	}
	
	public static void volume(double l,double b,double h) {
		System.out.println("volume of the cuboid : "+(l*b*h));
		
		
	}
	
	public static void reverse(int a) {
		
		int rev=0;
		for( ;a!=0;)
		{
			int ld=a%10;
			rev=rev*10+ld;
			a=a/10;	
			
		}
		System.out.println("reverse value is : "+rev);
		
	}

}
