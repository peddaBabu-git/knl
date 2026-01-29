package arrays_strings_prog;

import java.util.Arrays;

public class Arrays_String10 {

	public static void main(String[] args) {
		String s1="RACE";
		String s2="CARE";
		
		char [] a1=s1.toCharArray();		//String to char array
		char [] a2=s2.toCharArray();
		
		Arrays.sort(a1);			//sorting
		Arrays.sort(a2);
		
		s1=Arrays.toString(a1);		//converting string
		s2=Arrays.toString(a2);
		
		if(s1.equals(s2))
		{
			System.out.println("Anagram..");
		}
		else
		{
			System.out.println("Not anagram...!!");
		}
		
	}
}
