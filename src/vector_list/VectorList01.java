package vector_list;

import java.util.Vector;

public class VectorList01 {

	public static void main(String[] args) {
		Vector<String> v=new Vector<String>();
		v.add("banana");
		v.add("Apple");
		v.add("pain apple");
		System.out.println(v);
		
		v.add(1,"mango");
		System.out.println(v);
		
		v.remove(2);
		System.out.println(v);
		System.out.println("===============");
		
		for(String e : v) {
			System.out.println(e);
		}
//		v.add("dragon");
//		System.out.println(v);

	}

}
