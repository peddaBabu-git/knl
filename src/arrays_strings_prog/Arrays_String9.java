package arrays_strings_prog;

import java.util.Arrays;

public class Arrays_String9 {

	public static void main(String[] args) {
		String s1="Apple";
		String s2="AppLE";
		
//		s1=s1.toUpperCase();
//		s2=s2.toUpperCase();
//		
//		boolean found=true;
//		
//		if(s1.length()!=s2.length())
//		{
//			System.out.println("this is not equal..");
//		}
//		else
//		{
//			for(int i=0; i<=s1.length()-1; i++)
//			{
//				if(s1.charAt(i)!=s2.charAt(i))
//				{
//					found=false;
//					break;
//				}
//			}
//			if(found)
//			{
//				System.out.println("Strings are equal...!!");
//			}
//			else
//			{
//				System.out.println("String are not equal...!!");
//			}
//		}
		
		// or
		
		if(s1.equalsIgnoreCase(s2))
		{
			System.out.println("equal..!!");
		}
		else
		{
			System.out.println("not equal..!!");
		}
		
	}
}
