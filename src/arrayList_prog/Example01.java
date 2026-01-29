package arrayList_prog;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class Example01 {	//remove duplicates

	public static void main(String[] args) {
//		ArrayList<Integer> l1=new ArrayList<>(List.of(2,3,3,4,4,5,6,5,7,7,7,1));
//		System.out.println("Original : "+l1);
//		ArrayList<Integer> l2=new ArrayList<>();
//		
//		for(int i=0; i<=l1.size()-1; i++)
//		{
//			if(l2.contains(l1.get(i))==false)
//			{
//				l2.add(l1.get(i));
//			}
//		}
//		System.out.println("with out duplicates : "+l2);
		
		// or  in-build methods...
		
		ArrayList<Integer> l1=new ArrayList<>(List.of(2,3,3,4,4,5,6,5,7,7,7,1));
		System.out.println("Original : "+l1);
		HashSet hs=new HashSet(l1);
		l1.clear();
		l1.addAll(hs);
		System.out.println("with out dupli : "+l1);
		
	}
}
