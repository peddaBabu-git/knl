package arrayList_prog;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Example02 {

	public static void main(String[] args) {
//		ArrayList<Integer> l1=new ArrayList<>(List.of(1,2,3,4,5,6,7,8,9));
//		System.out.println("Original list : "+l1);
//		
//		ArrayList<Integer> l2=new ArrayList<>();
//		
//		for(int i=l1.size()-1; i>=0; i--)
//		{
//			l2.add(l1.get(i));
//		}
//		System.out.println("reverse arraylist : "+l2);
		
	//	or
		
		ArrayList<Integer> l1=new ArrayList<>(List.of(1,2,3,4,5,6,7,8,9));
		System.out.println("Original list : "+l1);
		Collections.reverse(l1);
		System.out.println("In build : "+l1);
	}
}
