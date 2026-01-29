package arrays;

import java.util.Arrays;			//interview question..using sort method

public class Interview01 {

	public static void main(String[] args) {
		int []a= {34,52,16,55,39};
		int n=3;
		int minv=0;
		
		Arrays.sort(a);
		
		//for(int i=0; i<=a.length-1; i++)
		//{
			for(int j=0; j<=n-1; j++)
			{
				minv=a[j];
			}
			System.out.println(n+"rd largest element is : "+minv);
		}

	//}

}
