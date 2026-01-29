package linked_list;

import java.util.LinkedList;
import java.util.List;

public class Example01 {

	public static void main(String[] args) {
//		LinkedList<String> ll=new LinkedList<String>(List.of("Raju","kiran","varun"));
//		String value="varun";
//		for(int i=0; i<=ll.size()-1; i++)
//		{
//			if(ll.get(i).equals(value))
//			{
//				ll.remove(i);
//				
//			}
//		}
//		System.out.println(ll);
		
		
		//		or
		
		LinkedList<String> l1=new LinkedList<>(List.of("raju","rama","yallu","verr"));
		String value="verr";
		
		for(int i=0; i<=l1.size()-1; i++)
		{
			if(l1.get(i)==value)
			{
				l1.remove(i);
			}			
		}
		System.out.println(l1);
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
