package arrays;

public class Arrays_test010 {

	public static void main(String[] args) {
		
		//		   0 1 2 3
		int [] a= {2,3,2,5,3,2,5,3,2};
		int count=0;
		
		for(int i=0; i<=a.length-1; i++)
		{
			boolean found=false;
			for(int j=0; j<=i-1; j++)		//i-1 why..because of -1 is self searching no
			{
				if(a[j]==a[i])			//searching repiting world 
				{
					found =true;
					break;
				}
			}
			if(found==false)
			{
				count++;
			}
		}
		System.out.println("Count of num of digits : "+count);

	}
}
