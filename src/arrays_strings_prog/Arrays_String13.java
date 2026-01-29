package arrays_strings_prog;

import java.util.Arrays;

public class Arrays_String13 {

	public static void main(String[] args) {
		
		String [] s= {"east","west","north","south"};
		
//		for(int cycle=1; cycle<=s.length-1; cycle++)
//		{
//			for(int i=0; i<=s.length-2; i++)
//			{
//				if(s[i].compareTo(s[i+1])>0)
//				{
//					String temp=s[i];
//					s[i]=s[i+1];
//					s[i+1]=temp;
//				}
//			}
//		}
//		System.out.println(Arrays.toString(s));
		
		// or
		Arrays.sort(s);
		System.out.println(Arrays.toString(s));
		

		
	
//		String [] a = {"east", "west", "north", "south"};
//		for(int cycle = 1;cycle<=a.length-1;cycle++)
//		{
//			for(int i = 0;i<=a.length-2;i++)
//			{
//				if(a[i].compareTo(a[i+1])>0)
//				{
//				String temp = a[i];
//				a[i] = a[i+1];
//				a[i+1] = temp;
//				}
//			}
//		}
//		System.out.println(Arrays.toString(a));
	}
}
