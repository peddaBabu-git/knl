package arrays;

import java.util.Arrays;

public class Arrays_test012 {

	public static void main(String[] args) {
		int [] a={23,56,78};
		int n=45;
		int [] b=new int[a.length+1];
		
		for(int i=0; i<=a.length-1; i++)
		{
			b[i]=a[i];
		}
		b[b.length-1]=n;
		System.out.println(Arrays.toString(b));

		
//		int [] a={23,56,78};
//		int n=45;
//		int [] b=new int[a.length+2];
//		
//		for(int i=0; i<=a.length-1; i++)
//		{
//			b[i]=a[i];
//		}
//		b[b.length-1]=n;
//		System.out.println(Arrays.toString(b));
		
		// another prog
		
//		int [] a={23,56,78};
//		int n=45;
//		int [] b=new int[a.length+2];
//		
//		for(int i=0; i<=a.length-1; i++)
//		{
//			b[i]=a[i];
//		}
//		b[b.length-2]=n;
		
		//anthor prog
		
//		int [] a={23,56,78};
//		int n=45;
//		int [] b=new int[a.length+3];
//		
//		for(int i=0; i<=a.length-1; i++)
//		{
//			b[i]=a[i];
//		}
//		b[b.length-2]=n;
	}
}
