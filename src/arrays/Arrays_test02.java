package arrays;

import java.util.Arrays;
import java.util.Scanner;

public class Arrays_test02 {

	public static void main(String[] args) {
	
		Scanner scn=new Scanner(System.in);
		System.out.print("Enter Array Size : ");
		int size=scn.nextInt();
		
		int [] a=new int[size];
		
		System.out.print("Enter one by one array value");
		for(int i=0; i<=a.length-1; i++)
		{
			a[i]=scn.nextInt();
//			System.out.println(a[i]);
		}
		System.out.println(Arrays.toString(a));
		
//		System.out.println(a[0]);
//		System.out.println(a[1]);
//		System.out.println(a[2]);
//		System.out.println(a[3]);
//		System.out.println(a[4]);
		
//		for(int i=0; i<=a.length-1; i++)
//		{
//			System.out.println(a[i]);
//		}
		

	}
}
