package linked_list;

import java.util.LinkedList;
import java.util.List;

public class Example05 {

	public static void main(String[] args) {
		LinkedList<Integer> ll1=new LinkedList<Integer>(List.of(10,20,30,40,50));
		int k=3;
		for(int i=1; i<=k; i++)
		{
			Integer lastElement=ll1.getLast();
			ll1.removeLast();
			ll1.addFirst(lastElement);
			
		}
		System.out.println(ll1);
	}

}
