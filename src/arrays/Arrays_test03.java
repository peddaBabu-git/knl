package arrays;
import java.util.*;

public class Arrays_test03 {				

	public static void main(String[] args) {
		Scanner scn=new Scanner(System.in);
		System.out.print("Enter array size : ");
		int size=scn.nextInt();
		
		int [] a=new int[size];			//array is a variable or //a
		System.out.print("Enetr one by one array value : ");
		for(int i=0; i<=a.length-1; i++)
		{
			a[i]=scn.nextInt();
		}
		
		System.out.println("Even elements of array values : ");
		for(int i=0; i<=a.length-1; i++)
		{
			if(a[i]%2==0)
			{
				System.out.println(a[i]);
			}
		}
		
	}

}
