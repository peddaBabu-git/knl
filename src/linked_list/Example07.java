package linked_list;

import java.util.LinkedList;
import java.util.List;

public class Example07 {

	public static void main(String[] args) {
		LinkedList<Integer> l1=new LinkedList<Integer>(List.of(3,5,8,5,10,2,1));
		LinkedList<Integer> before=new LinkedList<Integer>();
		LinkedList<Integer> after=new LinkedList<Integer>();
		int x=5;
		for(int i=0; i<=l1.size()-1; i++)
		{
			if(l1.get(i)<x)
			{
				before.add(l1.get(i));
			}
			else
			{
				after.add(l1.get(i));
			}
		}
		l1.clear();
		l1.addAll(before);
		l1.addAll(after);
		System.out.println(l1);
		
	}

}
