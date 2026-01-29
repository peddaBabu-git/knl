package arrays;

import java.util.Arrays;

public class Arrays_test011 {

	public static void main(String[] args) {
	int [] a={2,3,2,5,3,9,2,9};
	
	int diff = 0;
	int count=0;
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
			count++;
//			diff=diff*10+a[i];
		}
	}
	System.out.println("print diff numbers in arrays : "+count);
	
//	int index=0;						//own way creation...
//	int [] b=new int[count];			//also correct answer
//	
//	while(diff!=0)
//	{
//	int ld=diff%10;
//	b[index]=ld;
//	diff=diff/10;
//	index++;
//	
//	}
//	
//	System.out.println(Arrays.toString(b));
	
	int [] b=new int[count];
	int index=0;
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
			b[index]=a[i];
			index++;
		}
	}
	System.out.println(Arrays.toString(b));
	
		
	}
}






















