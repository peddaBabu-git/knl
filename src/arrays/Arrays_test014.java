package arrays;

import java.util.Arrays;

public class Arrays_test014 {

	public static void main(String[] args) {
//		int [] a= {23, 34, 45, 56};
//		int n=100;
//		int [] b=new int [a.length+1];
//		int index=2;
//		
//		for(int i=0; i<=b.length-1; i++)
//		{
//			if(i<index)
//			{
//				b[i]=a[i];
//			}
//			else if(i==index)
//			{
//				b[i]=n;
//			}
//			else 
//			{
//			b[i]=a[i-1];	
//			}
//		}
//		System.out.println(Arrays.toString(b));
		
		
		//or advanced...!!
		
		//				 100	  200
		int [] a= {11,22,33,44,55,66,77};
		int n1=100;
		int n2=200;
		int [] b=new int[a.length+2];
		int index1=2;
		int index2=6;
		
		
		for(int i=0; i<=b.length-1; i++)
		{
			if(i<index1)
			{
				b[i]=a[i];
			}
			else if(i==index1)
			{
				b[i]=n1;
			}
			else if(i<index2)
			{
				b[i]=a[i-1];
			}
			else if(i==index2)
			{
				b[i]=n2;
			}
			else
			{
				b[i]=a[i-2];
			}
		}
		System.out.println(Arrays.toString(b));
		
		
		
		
		
		
		
//		int [] a= {22,33,44,55};				//own way
//		int n=100;
//		int [] b=new int[a.length+1];
//		b[2]=n;
//		
//		for(int i=0; i<=b.length-4; i++)
//		{
//			b[i]=a[i];
//		}
//		for(int j=3; j<=b.length-1;j++)
//		{
//			b[j]=a[j-1];
//		}
//		System.out.println(Arrays.toString(b));
//		System.out.println(Arrays.toString(a));
		
		
	}
}
