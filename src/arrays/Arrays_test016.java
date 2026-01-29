package arrays;

public class Arrays_test016 {

	public static void main(String[] args) {
		int [] a= {2,3,2,3,5,2,3,5,3};
			
		for(int i=0; i<=a.length-1; i++)
		{
			boolean found=false;
			for(int j=0; j<=i-1; j++)
			{
				if(a[j]==a[i])
				{
					found=true;
					break;
				}
			}
			
			if(found==false)
			{
				int count=0;
				for(int j=0; j<=a.length-1; j++)
				{
					if(a[j]==a[i])
					{
					count++;	
					}
				}
				System.out.println(a[i]+" is reppeated "+count+" times");
			}
		}
	}
}









