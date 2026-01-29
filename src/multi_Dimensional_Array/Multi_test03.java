package multi_Dimensional_Array;

public class Multi_test03 {			//substraction

	public static void main(String[] args) {
		int [][]a= {{1,2,1},{3,2,3},{3,1,2}};
		int [][]b= {{3,1,1},{1,2,1},{3,2,3}};
		int [][]c=new int[3][3];
		
		
//		for(int i=0; i<=a.length-1; i++)
//		{
//			for(int j=0; j<=a[i].length-1; j++)
//			{
//				c[i][j]=a[i][j]-b[i][j];
//				System.out.print(" "+c[i][j]+" ");		//this is short way
//			}
//			System.out.println();
//		}
		
		for(int i=0; i<=a.length-1; i++)
		{
			for(int j=0; j<=a[i].length-1; j++)
			{
				c[i][j]=a[i][j]-b[i][j];
			}
		}
		System.out.println("Substraction of matrix is : ");
		
		
		for(int i=0; i<=a.length-1; i++)
		{
			for(int j=0; j<=a[i].length-1; j++)
			{
				System.out.print(" "+c[i][j]+" ");
			}
			System.out.println();
		}

	}
}
