package linked_list;

import java.util.LinkedList;
import java.util.List;

public class Example04 {	//remove duplicates

	public static void main(String[] args) {
		LinkedList<Integer> ll1=new LinkedList<Integer>(List.of(10,20,30,40,30,20,10,20));
		LinkedList<Integer> ll2=new LinkedList<Integer>();

		for(int i=0; i<=ll1.size()-1; i++)
		{
			if(ll2.contains(ll1.get(i))==false)
			{
				ll2.add(ll1.get(i));
				
			}
		}
		System.out.println(ll2);
	}

}
