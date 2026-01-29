package Loops_prog;

import java.util.Scanner;

public class Arm_strong_num {

	public static void main(String[] args) {				//[  125===1^3+2^3+3^3  ]
		Scanner scn=new Scanner(System.in);
		System.out.print("Enter a number:");
		int num=scn.nextInt();
		
		int temp=num;
		int count=0;
		while(temp!=0)
		{
			count++;
			
			temp=temp/10;	
		}
		
		int sum=0;
		temp=num;
		while(temp!=0)
		{
			int ld=temp%10;
			
			int p=1;
			for(int i=1;i<=count;i++)
			{
				p=p*ld;
			}
			
			sum=sum+p;
			
			temp=temp/10;
			
		}
		//System.out.println("Arm strong number is:"+sum);
		
		if(sum==num)
		{
			System.out.println("Arm storng number");
		}
		else
		{
			System.out.println("not Arm storng number");

		}
		

		

	}

}
