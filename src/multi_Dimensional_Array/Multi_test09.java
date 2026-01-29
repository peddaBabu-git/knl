package multi_Dimensional_Array;

public class Multi_test09 {

	public static void main(String[] args) {		//2 matrixs equal or not
		
		int [][]a= {{1,2,3},{4,5,6},{7,8,9}};
		int [][]b= {{1,2,3},{4,5,7},{7,8,9}};
		boolean found=true;
		
		for(int i=0; i<=a.length-1; i++)
		{
			for(int j=0; j<=a[i].length-1; j++)
			{
				if(a[i][j]!=b[i][j])
				{
					found=false;
					break;
				}
			}
		}
		if(found)
		{
			System.out.println("Equal...!!");
		}
		else
		{
			System.out.println("Not equal...!!");
		}
		
		
	}
}
