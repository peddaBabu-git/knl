package methods;

public class Method_with_arg_return1 {

	public static void main(String[] args) {
		System.out.println("start");
		printvalue(15);
		System.out.println("end");
	}
	
	public static void printvalue(int k) {
		
		if(k==15)
		{
			return;
			
		}
		System.out.println("given value is : "+k);
	}

}
