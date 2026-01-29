package Loops_prog;
import java.util.Scanner;

public class Hcf_calcu {

	public static void main(String[] args) {
		Scanner scn=new Scanner(System.in);
		System.out.print("Enter x and y values :");
		int x=scn.nextInt();
		int y=scn.nextInt();
		
		int hcf=0;
		for(int i=1;i<=x && i<=y;i++)
		{
			if(x%i==0 && y%i==0)
			{
				hcf=i;
				
			}
			
		}
		System.out.println("hcf value is "+hcf);

	}

}
