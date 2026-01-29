package arrayList_prog;

import java.util.ArrayList;
import java.util.List;

public class Example04 {

	public static void main(String[] args) {
		ArrayList<Integer> l1=new ArrayList<>(List.of(1,2,3,4));
		ArrayList<Integer> l2=new ArrayList<>(List.of(5,6,7,8));
		
		System.out.println("list1 : "+l1);
		System.out.println("list2 : "+l2);
		
		//l1.merge.All(l2);		error..
		l1.addAll(l2);		//merged
		System.out.println("merged : "+l1);
		
	}

}
