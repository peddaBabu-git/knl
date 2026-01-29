package arrays;			//print largest...
import java.util.Arrays;
import java.util.Scanner;

public class Arrays_test08 {

	public static void main(String[] args) {
		
		
//		int [] arr= {123, 124, 234, -345, 456};
//		int max=arr[0];
//		for(int i=0; i<=arr.length-1; i++)
//		{
//			if(arr[i]>max)
//			{
//				max=arr[i];
////				System.out.println(arr[i]);
//			}
//		}
//		System.err.println("Largest number is : "+max);

		
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter array size : ");
		int size=sc.nextInt();
		int [] a=new int[size];
		System.out.print("Enter one by one array values : ");
		
		for(int i=0; i<=a.length-1; i++)
		{
			a[i]=sc.nextInt();
		}
		System.out.println(Arrays.toString(a));
		System.out.println();
		
		int max=a[1];
		for(int i=0; i<=a.length-1; i++)
		{
			if(a[i]>max)
			{
				max=a[i];
			}
		}
		System.out.println("Largest number is : "+max);
		
		
		
	
		
		
	}
}
