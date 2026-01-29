package arrayList_prog;

import java.util.ArrayList;
import java.util.List;

public class Example06 {

	public static void main(String[] args) {	//convert arraylist into array...
//		ArrayList<String> a1=new ArrayList<>(List.of("apple","banana","cat"));
//		String[] arr=a1.toArray(new String[0]);
//		
//		System.out.println("Original array : "+a1);
//		System.out.print("array : ");
//		
//		for(String s : arr)
//		{
//			System.out.print(" "+s);
//		}
		
		
//		7th question...
		
//		ArrayList<Integer> a1=new ArrayList<>(List.of(10,20,30,40));
//		System.out.println(a1);
//		
//		boolean t=false;
//		int n=15;
//		for(int i=0; i<=a1.size()-1; i++)
//		{
//			if(n==a1.get(i))
//			{
//				System.out.println("Yes : "+n);
//				t=true;
//				break;
//			}
//			
//			
//		}
//		if(t==false)
//		{
//			System.out.println(n+" Not contained...!!");
//		}
//		
		
		
		// 8th question 
		
//		ArrayList<String> a1=new ArrayList<>(List.of("apple","banana","mango","apple","mango"));
//		ArrayList<String> a2=new ArrayList<>();
//		
//		System.out.println("original : "+a1);
//		System.out.println();
//		
//		for(int k=0; k<=a1.size()-1; k++)
//		{
//			if(a2.contains(a1.get(k))==false)
//			{
//				a2.add(a1.get(k));
//			}
//		}
//		
//			for(int i=0; i<=a2.size()-1; i++)
//			{
//			int count=0;
//			
//				for(int j=0; j<=a1.size()-1; j++)
//				{
//					if(a1.get(i)==a1.get(j))
//					{
//						count++;
//					}
//					
//				}
//				System.out.println(a1.get(i)+" repeated "+count+" times");	
//				
//			}
//		
		
		
		//	9th program
		
		
		ArrayList<Integer> a1=new ArrayList<>(List.of(1,2,3,4,5,6,7,8,9));
		ArrayList<Integer> a2=new ArrayList<>();
		System.out.println("original : "+a1);
		
		for(int i=0; i<=a1.size()-1; i++)
		{
			 if(a1.get(i)%2!=0)
			 {
				 a2.add(a1.get(i));
			 }
		}
		System.out.println("Odd : "+a2);
		
		
		
		
		
	}
}
