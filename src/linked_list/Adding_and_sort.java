package linked_list;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class Adding_and_sort {

	public static void main(String[] args) {
//		LinkedList<Integer> l1=new LinkedList<>();
//		LinkedList<Integer> l2=new LinkedList<>();
//		l1.add(10);
//		l1.add(40);
//		l1.add(50);
//		l1.add(60);
//		l2.add(20);
//		l2.add(70);
//		l2.add(30);
//		System.out.println(l1);
//		System.out.println(l2);
//		l1.addAll(l2);
//		System.out.println(l1);
//		Collections.sort(l1);
//		System.out.println(l1);
									//with out inbuilt
		LinkedList<Integer> l1=new LinkedList<>(List.of(10,40,50,60));
		LinkedList<Integer> l2=new LinkedList<>(List.of(20,70,30));
		System.out.println(l1);
		System.out.println(l2);
		//both adding arrays
		LinkedList<Integer> l3=new LinkedList<>();
		int a=l1.size() + l2.size();
		
		for(int i=0; i<a; i++)
		{
			if(i<l1.size())
			{
				l3.add(l1.get(i));
			}
			else
			{
				l3.add(l2.get(i-l1.size()));
			}
		}
		System.out.println(l3);
		//sorting
		for (int i = 0; i < l3.size(); i++) {
            for (int j = 0; j < l3.size() - 1; j++) {
                if (l3.get(j) > l3.get(j + 1)) {
                    int temp = l3.get(j);
                    l3.set(j, l3.get(j + 1));
                    l3.set(j + 1, temp);
			}
		}
		
	}
		System.out.println(l3);
}
}
