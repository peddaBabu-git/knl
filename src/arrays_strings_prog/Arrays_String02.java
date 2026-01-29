package arrays_strings_prog;
import java.util.Arrays;
import java.util.Scanner;

public class Arrays_String02 {

	public static void main(String[] args) {
		
		Scanner scn=new Scanner(System.in);
		System.out.print("Enter a String array : ");
		String s1=scn.nextLine();
		
		for(int i=0; i<=s1.length()-1; i++)
		{
			char ch=s1.charAt(i);
			if(ch>='A' && ch<='Z')
			{
				System.out.println(ch);
			}
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
//		String s="HeLLo";
//		
//		for(int i=0; i<=s.length()-1; i++)
//		{
//			char ch=s.charAt(i);
//			if(ch>='A' && ch<='Z')
//			{
//				System.out.println(ch);
//			}
//		}
		
	}
}
