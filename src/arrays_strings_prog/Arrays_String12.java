package arrays_strings_prog;

import java.util.Arrays;

public class Arrays_String12 {

	public static void main(String[] args) {		//char to String...
		
		char [] ch={'k','p','r','c'};
		String [] s=new String[ch.length];
		
		for(int i=0; i<=ch.length-1; i++)
		{
			s[i]=String.valueOf(ch[i]);  //char to String converting...
		}
		System.out.println(s);
		
		
//		public class Arrays_String12 {
//		    public static void main(String[] args) {
//		        char[] ch = {'k','p','r','c'};
//		        String[] s = new String[ch.length];
//
//		        for(int i = 0; i < ch.length; i++) {
//		            s[i] = String.valueOf(ch[i]); // convert char to String
//		        }
//
//		        System.out.println(Arrays.toString(s));
//		    }
//		}
	}
}
