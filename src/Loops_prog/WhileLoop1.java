package Loops_prog;
import java.util.Scanner;

public class WhileLoop1 {

	public static void main(String[] args) {
		Scanner scn=new Scanner(System.in);
		System.out.print("enter how many times print HAPPY :");
		int x=scn.nextInt();
		
		int i=1;
		while(i<=x)
		{
			System.out.println("HAPPY");
			i++;
		}

	}

}
