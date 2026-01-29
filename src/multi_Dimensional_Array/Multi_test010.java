package multi_Dimensional_Array;

public class Multi_test010 {

	public static void main(String[] args) {		//sum of rows & colums
		
			int [][]a= {{1,2,3},{4,5,6},{7,8,9}};
			
			for(int i=0; i<=a.length-1; i++)
			{
				int sum=0;
				for(int j=0; j<=a[i].length-1; j++)
				{
					sum=sum+a[i][j];
				}
				System.out.println("Rows --> "+(i+1)+" sum : "+sum);
			}
			//coloums
			for(int i=0; i<=a.length-1; i++)
			{
				int sum=0;
				for(int j=0; j<=a[i].length-1; j++)
				{
					sum=sum+a[j][i];
				}
				System.out.println("Coloums -->"+(i+1)+" sum : "+sum);
			}
			
	}
}
