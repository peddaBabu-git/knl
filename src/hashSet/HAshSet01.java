package hashSet;

import java.util.HashSet;

public class HAshSet01 {

	public static void main(String[] args) {
		
		HashSet<String> h=new HashSet<String>();
		h.add("Apple");
		h.add("Banana");
		h.add("mango");
		h.add("grapes");
		
		h.add("Banana");	//duplicate values not allowed
		
		System.out.println("Result : "+h);
		
	}

}
