package arrays_strings_prog;

public class Arrays_String05 {

	public static void main(String[] args) {
		String s1="madam";
		
//		boolean found=true;
//		
//		int i=0;
//		int j=s1.length()-1;
//		
//		//s1 = s1.toLowerCase();
//		System.out.println(s1);
//		
//		while(i<j)
//		{
//			if(s1.charAt(i)!=s1.charAt(j))
//			{
//				found=false;
//				break;
//			}
//			else
//			{
//				i++;
//				j--;
//			}
//		}
//		if(found)
//		{
//			System.out.println("this is palindrone...!");
//		}
//		else
//		{
//			System.out.println("this is not palindrone...!!");
//		}
		
		s1=s1.toLowerCase();
		
		int a=0;
		int b=s1.length()-1;
		
		boolean found=true;
		
		while(a<b)
		{
			if(s1.charAt(a)==s1.charAt(b))
			{
				a++;
				b--;
			}
			else
			{
				found=false;
				break;
			}
		}
		if(found)		//if(found==true) this is also same...
		{
			System.out.println("this is palindrone..");
		}
		else
		{
			System.out.println("this is not palindrone...!!");
		}
		
	}
}
















