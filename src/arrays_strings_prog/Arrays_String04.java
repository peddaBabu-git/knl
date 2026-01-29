package arrays_strings_prog;

import java.util.Scanner;
import java.util.Arrays;

public class Arrays_String04 {

	public static void main(String[] args) {
//		String s1="Pedda Raju";
//		String s2="";
//		
//		for(int i=s1.length()-1; i>=0; i--)
//		{
//			s2+=s1.charAt(i);
//		}
//		System.out.println(s2);
		
		
		Scanner scn=new Scanner(System.in);
		System.out.print("Enter a String array and convert reverse : ");
		String s1=scn.nextLine();
		String s2="";
		
		for(int i=s1.length()-1; i>=0; i--)
		{
			s2+=s1.charAt(i);
		}
		System.out.println("Reverse array is : "+s2);
	}
}
