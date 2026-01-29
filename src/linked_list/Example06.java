package linked_list;

import java.util.LinkedList;
import java.util.List;

public class Example06 {

	public static void main(String[] args) {
		LinkedList<Integer> l1=new LinkedList<Integer>(List.of(10,20,30,40,50));
		LinkedList<Integer> l2=new LinkedList<Integer>(List.of(30,60,40,80));
		
		for(int i=0; i<=l2.size()-1; i++)
		{
			if(l1.contains(l2.get(i))==false)
			{
				l1.add(l2.get(i));
			}
		}
		System.out.println(l1);
		
		
	}

}
