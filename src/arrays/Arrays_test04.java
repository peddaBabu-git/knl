package arrays;
import java.util.Scanner;

public class Arrays_test04 {

	public static void main(String[] args) {
		Scanner scn=new Scanner(System.in);
		System.out.print("Enter array size : ");
		int size=scn.nextInt();
		int [] a=new int[size];
		System.out.print("Enter one by one array value : ");
		
		for(int i=0; i<=a.length-1; i++)
		{
			a[i]=scn.nextInt();
		}
		System.out.println("Negative array values : ");
		for(int i=0; i<=a.length-1; i++)
		{
			if(a[i]<0)
			{
				System.out.println(a[i]);
			}
		}
		

	}
}
