package arrays_strings_prog;
import java.util.Scanner;

public class Arrays_String03 {

	public static void main(String[] args) {
//		String s1="ABcde123@#";
//		int uppercount=0;
//		int smallcount=0;
//		int numcount=0;
//		int specialcount=0;
//		
//		for(int i=0; i<=s1.length()-1; i++)
//		{
//			char ch=s1.charAt(i);
//			if(ch>='A' && ch<='Z')
//			{
//				uppercount++;
//			}
//			else if(ch>='a' && ch<='z')
//			{
//				smallcount++;
//			}
//			else if(ch>='0' && ch<='9')
//			{
//				numcount++;
//			}
//			else
//			{
//				specialcount++;
//			}
//		}
//		System.out.println("Number of upper case : "+uppercount);
//		System.out.println("Number of lower case : "+smallcount);
//		System.out.println("Number of digits : "+numcount);
//		System.out.println("Number of special characters : "+specialcount);

		Scanner scn=new Scanner(System.in);
		System.out.print("Enter a String array : ");
		String s=scn.nextLine();
		
		int uppercount=0;
		int lowercount=0;
		int numcount=0;
		int specialcount=0;
		
		for(int i=0; i<=s.length()-1; i++)
		{
			char ch=s.charAt(i);
			
			if(ch>='A' && ch<='Z')
			{
				uppercount++;
			}
			else if(ch>='a' && ch<='z')
			{
				lowercount++;
			}
			else if(ch>='0' && ch<='9')
			{
				numcount++;
			}
			else
			{
				specialcount++;
			}
		}
		System.out.println("No.of uppercase : "+uppercount);
		System.out.println("No.of lowercase : "+lowercount);
		System.out.println("No.of numcount : "+numcount);
		System.out.println("No.of specialcount : "+specialcount);
	}
}
