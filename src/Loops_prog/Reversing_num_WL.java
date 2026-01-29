package Loops_prog;
import java.util.Scanner;

public class Reversing_num_WL {

	public static void main(String[] args) {
		Scanner scn=new Scanner(System.in);
		System.out.print("enter a number:");
		int num=scn.nextInt();
		
		int rev=0;
	
		while(num!=0)
		{
			int ld=num%10;
			
			rev=rev*10+ld;
			
			num=num/10;
			
		}
		
		System.out.println("Reverse number is :"+rev);
	}

}
