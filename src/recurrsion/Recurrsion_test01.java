package recurrsion;

public class Recurrsion_test01 {		//1 to 5 print

	public static void main(String[] args) {
		run(1);	
	}
	public static void run(int n) {
		if(n==6)
		{
			return;
		}
		System.out.println(n);
		run(n+1);
	}
	
//	public static void run(int n) {
//		if(n!=6) {
//			System.out.println(n);
//			run(n+1);
//		}
//		else
//		{
//			return;
//		}
//	}
}
