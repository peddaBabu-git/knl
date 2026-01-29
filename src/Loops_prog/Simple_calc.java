package Loops_prog;
import java.util.Scanner;

public class Simple_calc {				//do while loop

	public static void main(String[] args) {
		Scanner scn=new Scanner(System.in);
		System.out.println("====================================");
		System.out.println("		simple calculator		");
		int exit=1;
		do
		{
		System.out.println("====================================");
		System.out.println("enter 1 for addition");
		System.out.println("enter 2 for subtraction");
		System.out.println("enter 3 for multiplication");
		System.out.println("enter 4 for division(quotient)");
		System.out.println("enter 5 for division(remainder)");
		System.out.println("====================================");
		
		System.out.print("enter your choice : ");
		int choice=scn.nextInt();
		System.out.println("====================================");
		
		System.out.print("enter first number : ");
		int x=scn.nextInt();
		System.out.print("enter second number : ");
		int y=scn.nextInt();
		System.out.println("====================================");
		
		switch (choice)
		{
		case 1:
		{
			System.out.println("you have choosen Addition");
			System.out.println("Answer is :"+(x+y));
		}
		break;
		case 2:
		{
			System.out.println("you have choosen substraction");
			System.out.println("Answer is :"+(x-y));
		}
		break;
		case 3:
		{
			System.out.println("you hava choosen multiplication");
			System.out.println("Answer is :"+(x*y));
		}
		break;
		case 4:
		{
			System.out.println("you have choosen division(quotient)");
			System.out.println("Answer is :"+(x/y));
		}
		break;
		case 5:
		{
			System.out.println("you have choosen division(reminder)");
			System.out.println("Answer is :"+(x%y));
		}
		break;
		default : System.out.println("enter valid number ");
		
		}
		System.out.println("enter 1 to continue");
		System.out.println("enter 0 to exit");
		System.out.print("enter here :");
		exit=scn.nextInt();
		}
		while(exit==1);
		System.out.println("===================================");
		System.out.println("		thank you..!		");
		System.out.println("===================================");
		
	}
		
		
		


}
