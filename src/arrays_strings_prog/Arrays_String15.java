package arrays_strings_prog;

import java.util.Arrays;

public class Arrays_String15 {		//own developed a program

	public static void main(String[] args) {
	
		String s1="ABCD";
		String [] a=s1.split("");
		Arrays.sort(a);
		//String newstr="";
		
		for(int i=0; i<=a.length-1; i++)
		{
			String newstr="";
			for(int j=i; j<=a.length-1; j++)
			{
				newstr=newstr+a[j];
				System.out.println(newstr);
			}
		}
		
	}
}
