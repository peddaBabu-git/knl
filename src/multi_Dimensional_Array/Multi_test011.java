package multi_Dimensional_Array;

public class Multi_test011 {

	public static void main(String[] args) {
		int [][]a= {{1,2,3},{4,5,6},{7,8,9}};
		
		int sum=0;
		for(int i=0; i<=a.length-1; i++)
		{
			
//			for(int j=0; j<=a[i].length-1; j++)
//			{
//				if(a[i][i]==a[j][j])
//				{
//					sum=sum+a[i][i];
//				}
//			}
			
			//  or
			
			sum=sum+a[i][i];
	
			
		}
		System.out.println("sum of diagonal is : "+sum);

	}
}
