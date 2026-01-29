package arrays_strings_prog;

public class Arrays_String07 {		//upper to lowercase

	public static void main(String[] args) {
//		String s="HELLO";
//		String l="";
//		
//		for(int i=0; i<=s.length()-1; i++)
//		{
//			char ch=s.charAt(i);
//			if(ch>='A' && ch<='Z')
//			{
//				ch=(char)(ch+32);
//			}
//			l=l+ch;
//		}
//		System.out.println(l);

//  or		
		
//		System.out.println(s.toLowerCase());
//		System.out.println(s.toUpperCase());
		
		
		String s1="RAJA BHAI";
		String l="";
		
		for(int i=0; i<=s1.length()-1; i++)
		{
			char ch=s1.charAt(i);
			if(ch>='A' && ch<='Z')
			{
				ch=(char)(ch+32);
			}
			l=l+ch;
		}
		System.out.println(l);
		
		
		
		
		
		
		
		
		
		
		
		
	}
}
