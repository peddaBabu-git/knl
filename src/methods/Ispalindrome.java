package methods;

public class Ispalindrome {

	public static void main(String[] args) {
		palindrome("madam");
		palindrome("hello");
	}
	
	public static void palindrome(String s) {
		String rev=new StringBuilder(s).reverse().toString();
		
		
		System.out.println("String is a plaindrome : "+s.equalsIgnoreCase(rev));
	}

}
