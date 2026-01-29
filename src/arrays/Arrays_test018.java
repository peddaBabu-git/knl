package arrays;

import java.util.*;

public class Arrays_test018 {

	public static void main(String[] args) {
		int [] a= {15,7,3,10,2};
		
//		Arrays.sort(a);
//		System.out.println(Arrays.toString(a));
		
		for(int cycle=0; cycle<=a.length-1; cycle++)
		{
			for(int i=0; i<=a.length-2; i++)
			{
				if(a[i]>a[i+1])
				{
					int temp=a[i];
					a[i]=a[i+1];
					a[i+1]=temp;
				}
			}
		}
		System.out.println(Arrays.toString(a));
	}
}
