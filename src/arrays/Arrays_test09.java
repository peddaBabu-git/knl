package arrays;

public class Arrays_test09 {

	public static void main(String[] args) {
		
		int [] a= {123, 124, 122, 134, 14};
		int min=a[0];
		 for(int i=0; i<=a.length-1; i++)
		 {
			if(a[i]<min)
			{
				min=a[i];
			}
		 }
		 System.out.println("Smallest value of array : "+min);

	}
}
