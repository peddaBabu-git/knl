package arrays;
import java.util.Scanner;

public class Arrays_test06 {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.print("Enter array size : ");
	int size=sc.nextInt();
	int [] arr=new int[size];
	System.out.println("Enter one by one array values : ");
	for(int i=0; i<=arr.length-1; i++)
	{
		arr[i]=sc.nextInt();
	}
	
	int product=1;
	for(int i=0; i<=arr.length-1; i++)
		
	{
		if(arr[i]>0)
		{
			product=product*arr[i];
			System.out.println("Passitive value in array : "+arr[i]);
		}
	}
	System.out.println("Product of arrays is : "+product);
	

	}
}
