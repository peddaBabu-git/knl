package arrays;

import java.util.Arrays;

public class Interview02 {

	public static void main(String[] args) {	//3rd highest number print..using sort methods...
		int []a= {34,52,16,55,44};
		int n=3;
		int highv=0;
		
		Arrays.sort(a);
	
		for(int i=a.length-1; i>=n-1; i--)
		{
			highv=a[i];
		}
		System.out.println(n+" highest number is "+highv);
	}
}
