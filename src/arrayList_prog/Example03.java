package arrayList_prog;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Example03 {

	public static void main(String[] args) {
		
		ArrayList<Integer> l1=new ArrayList<>(List.of(1,2,3,44,5,66,77,9));
		System.out.println("original array : "+l1);
		
		Collections.sort(l1, Collections.reverseOrder());	//desc
		System.out.println("desc order : "+l1);
		
		Collections.sort(l1);
		System.out.println("Asc order : "+l1);
		
	}
}
