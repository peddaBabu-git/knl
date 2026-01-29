package Loops_prog;
import java.util.Scanner;

public class strong_num_WL {

	public static void main(String[] args) {
		Scanner scn=new Scanner(System.in);
		System.out.print("Enter a number 3 more than :");
		int num=scn.nextInt();
		int sum=0;
		int temp=num;
		
		while (num!=0)
		{
			int ld=num%10;
//=====================================
			int fact=1;
			for(int i=1;i<=ld;i++)
			{
				fact=fact*i;
			}
//=====================================		
			
			sum=sum+fact;
			
			num=num/10;
			
		}
		System.out.println("sum of factorial is "+sum);
		
		if(temp==sum)
		{
			System.out.println("is a strong number");
		}
		else
		{
			System.out.println("not is a strong number");
	
		}
		
		
	}

}
