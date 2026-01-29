package methods;

public class Method_without_arg_with_return2 {

	public static void main(String[] args) {
		int result=getvalue();
		System.out.println("sum of value is : "+result);

	}
	
	public static int getvalue() {
		int a=30,b=50;
		int sum=a+b;
		return sum;
		//System.out.println("sum of values : "+sum);
	}

}
