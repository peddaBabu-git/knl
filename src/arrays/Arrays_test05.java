package arrays;
import java.util.Scanner;

public class Arrays_test05 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter array size :");
		int size=sc.nextInt();
		double [] a=new double[size];
		System.out.print("eneter array one by one values : ");
		
		for(int i=0; i<=a.length-1; i++)
		{
			a[i]=sc.nextDouble();
		}
		
		double sum=0;
		for(int i=0; i<=a.length-1; i++)
		{
			sum=sum+a[i];
		}
		System.out.println("Sum of array values : "+sum);
		

	}
}
