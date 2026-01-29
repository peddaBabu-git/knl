package arrays_strings_prog;

import java.util.Arrays;

public class Arrays_String11 {			//string to char without tocharArray

	public static void main(String[] args) {
		
		String s="raju";
		char [] a=new char[s.length()];
		
		for(int i=0; i<=s.length()-1; i++)
		{
			a[i]=s.charAt(i);
		}
		//System.out.println(a);
		System.out.println(Arrays.toString(a));
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		//  or
		
//		String s="raja";
//		
//		char [] a=s.toCharArray();
//		
//		System.out.println(Arrays.toString(a));
	}
}
