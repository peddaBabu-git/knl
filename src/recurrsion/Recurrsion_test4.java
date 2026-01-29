package recurrsion;

public class Recurrsion_test4 {
	
	public static void main(String[] args) {
		
		System.out.println(sumofdigits(234));
	}
	
	public static int sumofdigits(int n) {
		if(n==0)
		{
			return 0;
		}
		return (n%10) + sumofdigits(n/10);
	}
	
}
