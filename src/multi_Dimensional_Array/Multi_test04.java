package multi_Dimensional_Array;

public class Multi_test04 {

	public static void main(String[] args) {
		int [][]a= {{2,2,2},{2,2,2},{2,2,2}};
		int [][]b= {{3,3,3},{3,3,3},{3,3,3}};
		int [][]c=new int[3][3];
		
//		for(int i=0; i<=a.length-1; i++)
//		{
//			for(int j=0; j<=a[i].length-1; j++)
//			{
//				c[i][j]=a[i][j]*b[i][j];
//				System.out.print(" "+c[i][j]+" ");
//			}
//			System.out.println();
//		}

		for(int i=0; i<=b.length-1; i++)
		{
			for(int j=0; j<=b[i].length-1; j++)
			{
				c[i][j]=a[i][j]*b[i][j];
			}
		}
		System.out.println("Multiplication matrix is : ");
		System.out.println();
		
		for(int i=0; i<=c.length-1; i++)
		{
			for(int j=0; j<=c[i].length-1; j++)
			{
				System.out.print(" "+c[i][j]+" ");
			}
			System.out.println();
		}
	}
}
