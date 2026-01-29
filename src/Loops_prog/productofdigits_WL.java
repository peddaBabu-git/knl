package Loops_prog;
import java.util.Scanner;

public class productofdigits_WL {

	public static void main(String[] args) {
		Scanner scn=new Scanner(System.in);
		System.out.print("Enter a number :");
		int num=scn.nextInt();
		int prod=1;
		
		while(num!=0)
		{
			int ld=num%10;
			prod=prod*ld;
			num=num/10;
			
		}
			
			System.out.println("product value is :"+prod);
	}

}
