package recurrsion;

public class Recurrsion_test03 {

	public static void main(String[] args) {		//1 to 5 product
		System.out.println(product(5));

	}
	public static int product(int n) {
		if(n==0)
		{
			return 1;
		}
		return n*product(n-1);
	}

}
