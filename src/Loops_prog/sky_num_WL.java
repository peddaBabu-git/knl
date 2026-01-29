package Loops_prog;
import java.util.Scanner;

public class sky_num_WL {

	public static void main(String[] args) {			//ex:[1+2+3==1*2*3]
		Scanner scn=new Scanner(System.in);
		System.out.println("enter a 3 digit more than number :");
		int num=scn.nextInt();
		int sum=0;
		int prod=1;
		
		while(num!=0)
		{
			int ld=num%10;
			sum=sum+ld;
			prod=prod*ld;
			num=num/10;
		
		}
		if (sum==prod)
		{
			System.out.println("sky number");
		}
		else
		{
			System.out.println("not sky number");
		}
		
		

	}

}
