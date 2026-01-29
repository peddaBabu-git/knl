package arrays_strings_prog;

import java.util.Arrays;

public class Arrays_String14 {
	public static void main(String[] args) {
		String s="raju loves computer typing";
		String [] a=s.split(" ");
		Arrays.sort(a);
		String newStr="";
		
		for(int i=0; i<=a.length-1; i++)
		{
			if(i==a.length-1)
			{
				newStr=newStr+a[i];
			}
			else
			{
				newStr=newStr+a[i]+" ";
			}
		}
		System.out.println(Arrays.toString(a));
		System.out.println(newStr);
	}
}
