package Loops_prog;

import java.util.Scanner;

public class Lcm_calc {

	public static void main(String[] args) {
		Scanner scn=new Scanner(System.in);
		System.out.print("Enter a x and y values:");
		int x=scn.nextInt();
		int y=scn.nextInt();
		
		int lcm=0;
		
		for(int i=1;true;i++)
		{
			if((x*i)%y==0)
			{
				lcm=x*i;
				System.out.println("lcm is : "+lcm);
				break;
			}
			
		}

	}

}
