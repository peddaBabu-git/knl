package cursor;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class Iterator_ex01 {

	public static void main(String[] args) {
		LinkedList<Integer> list=new LinkedList<Integer>(List.of(12,45,34,7,9));
		
		if(list.isEmpty())
		{
			return;
		}
		else 
		{
			int min = Integer.MAX_VALUE;
			int max = Integer.MIN_VALUE;
			Iterator<Integer> itr=list.iterator();
		}
	}

}
