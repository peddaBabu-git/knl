package arrays;
import java.util.Arrays;
import java.util.Scanner;

public class Arrays_test07 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("enter array size : ");
		int size=sc.nextInt();
		int [] arr=new int[size];
		System.out.println("Enter one by one array value : ");
		for(int i=0; i<=arr.length-1; i++)
		{
			arr[i]=sc.nextInt();
		}
		System.out.println(Arrays.toString(arr));
		System.out.println();
		
		for(int i=0; i<=arr.length-1; i++)
		{
			int temp=arr[i];
			int sum=0;
			
			while(temp!=0)
			{
				int ld=temp%10;
				sum=sum+ld;
				temp=temp/10;
			}
			System.out.println(arr[i]+"sum of digit is ==> "+sum);
		}
		
//		Scanner sc=new Scanner(System.in);
//		System.out.print("enter array size : ");
//		int size=sc.nextInt();
//		int [] ar=new int[size];
//		System.out.print("Enter one by one array values :");
//		for(int i=0; i<=ar.length-1; i++)
//		{
//			ar[i]=sc.nextInt();
//		}
//		System.out.println(Arrays.toString(ar));
//		System.out.println();
//		
//		for(int i=0; i<=ar.length-1; i++)
//		{
//			int temp=ar[i];
//			int sum=0;
//			
//			while(temp!=0)
//			{
//				int ld=temp%10;
//				sum=sum+ld;
//				temp=temp/10;
//			}
//			System.out.println(ar[i]+" sum of value is : "+sum);
//		}
		
		
		

	}
}















