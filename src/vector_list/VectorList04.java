package vector_list;

import java.util.List;
import java.util.Vector;

public class VectorList04 {

	public static void main(String[] args) {
		Vector<Integer> v1=new Vector<Integer>(List.of(1,2,3,4,5));
		
		int k=2;
		
		for(int i=0; i<=k; i++)
		{
			Integer last=v1.getLast();
			v1.removeLast();
			v1.addFirst(last);
		}
		System.out.println(v1);
	}

}
