package multi_Dimensional_Array;

import java.util.Arrays;		//interview question

public class Test01 {

	public static void main(String[] args) {
		int [] a= {10,20,30,40,50};
		int n=3;
		
		for(int i=1; i<=n; i++)
		{
			int temp=a[0];
			for(int j=1; j<=a.length-1; j++)
			{
				a[j-1]=a[j];
			}
			a[a.length-1]=temp;
		}
		System.out.println(Arrays.toString(a));
	}

}
