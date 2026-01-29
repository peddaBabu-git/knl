package linked_list;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class RemoveLast {
	public static void main(String[] args) {		//using inbuild
//	LinkedList<Integer> l1=new LinkedList<Integer>();
//		l1.add(10);
//		l1.add(20);
//		l1.add(30);
//		l1.add(40);
//		l1.add(50);
//		l1.removeLast();
//		l1.removeFirst();
//		l1.addFirst(90);
//		l1.addLast(100);
//		System.out.println(l1);
		
		LinkedList<Integer> l1=new LinkedList<Integer>(List.of(10,20,30,40,50));
		System.out.println(l1);
		LinkedList<Integer> l2=new LinkedList<Integer>();		//without inbuild
		
		for(int i=0; i<=l1.size()-1; i++)
		{
			l2.add(l1.get(i));
			if(i==0)
			{
				l2.removeFirst();
				l2.add(90);
			}
			else if(i==l1.size()-1) {
				l1.removeLast();
				l1.addLast(100);
			}
			
		}
		System.out.println(l2);
		
		
	}
}
