package multi_Dimensional_Array;

public class Multi_test012 {

	public static void main(String[] args) {
		int [][]a= {{1,2,3},{4,5,6},{7,8,9}};
		int minor1=0;
		int minor2=0;
		
		for(int i=0; i<=a.length-1; i++)
		{
			for(int j=0; j<=a[i].length-1; j++)
			{
				if(i==j)
				{
					minor1=minor1+a[i][j];
				}
				
				if(i+j==2)
				{
					minor2=minor2+a[i][j];
				}
			}
		}
		System.out.println("major diagonal sum : "+minor1);
		System.out.println("major diagonal sum : "+minor2);
	}
}

