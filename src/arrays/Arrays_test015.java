package arrays;

import java.util.Arrays;

public class Arrays_test015 {

	public static void main(String[] args) {
		
		int [] a= {11,22,33,44};
		int [] b= {55,66,77,88};
		int [] c=new int[a.length+b.length];
		
		for(int i=0; i<=c.length-1; i++)
		{
			if(i<a.length)
			{
				c[i]=a[i];
			}
			else
			{
				c[i]=b[i-b.length];
			}
		}
		System.out.println(Arrays.toString(c));
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		//  own way  
		
//		int [] a= {11,22,33};
//		int [] b= {44,55,66};
//		int [] c=new int[a.length+b.length];
//		int index=3;
//		
//		for(int i=0; i<=c.length-1; i++)
//		{
//			if(i<index)
//			{
//				c[i]=a[i];
//			}
//			else 
//			{
//				c[i]=b[i-index];
//			}
//		}
//		System.out.println(Arrays.toString(c));
		
	}
}
