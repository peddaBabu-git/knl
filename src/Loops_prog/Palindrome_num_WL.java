package Loops_prog;
import java.util.Scanner;

public class Palindrome_num_WL {

	public static void main(String[] args) {

		Scanner scn=new Scanner(System.in);
		System.out.print("Enter a number 3 more than:");
		int num=scn.nextInt();
		int res=0;
		int temp=num;
		
		while(num!=0)
		{
			int ld=num%10;
			res=res*10+ld;
			num=num/10;
		}		
		
		System.out.println(temp);
		
		if (temp==res)
		{
			System.out.println(res+" is a palindrome number");
		}
		else {
			System.out.println(res+" is not palindrome number");

		}
			
		
		
	}

}
