package methods;

public class Method_with_arg_return2 {

	public static void main(String[] args) {
		
		System.out.println("Reverse value is : "+rev(143));
		System.out.println("Reverse value is : "+rev(1435));
		System.out.println("Reverse value is : "+rev(1345));
		System.out.println("Reverse value is : "+rev(987));
		
	}
	
	public static int rev(int num) {
		
		int rev=0;
		while(num!=0)
		{
			int ld=num%10;
			rev=rev*10+ld;
			num=num/10;
		}
		return rev;
	}

}
