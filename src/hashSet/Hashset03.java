package hashSet;

import java.util.HashSet;
import java.util.Set;

public class Hashset03 {

	public static void main(String[] args) {
		HashSet<Integer> h1=new HashSet<Integer>(Set.of(1,2,3,4,5));
		HashSet<Integer> h2=new HashSet<Integer>(Set.of(4,7,5,8));
		h1.retainAll(h2);
		System.out.println("Intersection of two sets is : "+h1);
	}

}
