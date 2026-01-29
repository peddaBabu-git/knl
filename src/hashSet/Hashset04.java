package hashSet;

import java.util.HashSet;
import java.util.Set;

public class Hashset04 {	//example

	public static void main(String[] args) {
		
		HashSet<Integer> h1=new HashSet<Integer>(Set.of(1,2,3,4,5));
		HashSet<Integer> h2=new HashSet<Integer>(Set.of(4,7,5,8));
		HashSet<Integer> h3=new HashSet<Integer>(Set.of(9,3,6,4,1));
		
		h1.addAll(h2);
		h1.addAll(h3);
		System.out.println("Result : "+h1);

	}

}
