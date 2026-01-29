package recurrsion;

public class Recurrsion_test5 {

	public static void main(String[] args) {
		
		System.out.println(reverse(234,0));
	}
	public static int reverse(int n,int rev) {
		if(n==0)
		{
			return rev;
		}
		rev=rev*10+(n%10);
		return reverse(n/10,rev);
	}
}
