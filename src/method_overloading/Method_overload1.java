package method_overloading;

public class Method_overload1 {

	public static void main(String[] args) {
		sum(20,30);
		
		
	}
	public static void sum(int x,int y) {
		System.out.println("sum of value is :"+(x+y));
		
	}
	public static void sum(int x,int y,int z) {
		System.out.println("sum of values :"+(x+y+z));
		
	}


}
