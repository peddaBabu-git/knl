package multi_Dimensional_Array;

public class Multi_test08 {

	public static void main(String[] args) {		//scalar matrix multiplication
		
		int [][]a= {{1,2,3},{4,5,6},{7,8,9}};
		int n=4;
		
		for(int i=0; i<=a.length-1; i++)
		{
			for(int j=0; j<=a[i].length-1; j++)
			{
				a[i][j]=a[i][j]*n;
			}
		}
		System.out.println("Scalar matrix multiplication : ");
		
		for(int i=0; i<=a.length-1; i++)
		{
			for(int j=0; j<=a[i].length-1; j++)
			{
				System.out.print(" "+a[i][j]+" ");
			}
			System.out.println();
		}
		
	}
}
