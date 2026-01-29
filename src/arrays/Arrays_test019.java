package arrays;

import java.util.Arrays;

public class Arrays_test019 {			//own prog

	public static void main(String[] args) {
		int [] a= {2,0,3,0,1,4,0,0,0};
		int [] b=new int[a.length];
		int index=b.length-1;
		
		
		for(int i=a.length-1; i>=0; i--)
		{
			if(a[i]!=0)
			{
				b[index]=a[i];
				index--;
			}
		}
		
		
		System.out.println(Arrays.toString(b));
	}
}
