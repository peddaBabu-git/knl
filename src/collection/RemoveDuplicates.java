package collection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

public class RemoveDuplicates {

	public static void main(String[] args) {
		
//		ArrayList al=new ArrayList<>(Arrays.asList(2,3,4,3,2));
//		ArrayList al2=new ArrayList<>();
//		
//		for(int i=0; i<=al.size()-1; i++)
//		{
//			if(al2.contains(al.get(i))==false)
//			{
//				al2.add(al.get(i));
//			}
//		}
//		System.out.println(al2);
		
		
		//			or

		ArrayList a1=new ArrayList<>(Arrays.asList(2,3,4,2,3));
		HashSet hs=new HashSet(a1);
		a1.clear();
		a1.addAll(hs);
		System.out.println(a1);
	
		
	}

}
