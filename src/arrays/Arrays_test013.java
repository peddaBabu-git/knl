package arrays;

import java.util.Arrays;

public class Arrays_test013 {

	public static void main(String[] args) {
		
		int [] a= {22,33,44,55};
		int n=190;
		int [] b=new int[a.length+1];
		b[0]=n;
		for(int i=0; i<=a.length-1; i++)
		{
			b[i+1]=a[i];
		}
		System.out.println(Arrays.toString(b));
		
		
		
		
//		int []a= {22,33,44,55};
//		int n=190;
//		int []b=new int[a.length+1];
//		b[0]=n;
//		
//		for(int i=1;i<=b.length-1;i++)
//		{
//			b[i]=a[i-1];
//		}
//		System.out.println(Arrays.toString(b));
	}
}
