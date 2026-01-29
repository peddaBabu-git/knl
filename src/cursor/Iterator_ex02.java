package cursor;

import java.util.ArrayList;
import java.util.Iterator;

public class Iterator_ex02 {

	public static void main(String[] args) {
		ArrayList<String> list=new ArrayList<String>();
		list.add("ABCD");
		list.add("EF");
		list.add("GHI");
		list.add("JKlmn");
		list.add("opqrst");
		Iterator<String> itr=list.iterator();
		
		while(itr.hasNext())
		{
			String next=itr.next();
			if(next.length()<=3)
			{
				itr.remove();
			}
		}
		System.out.println(list);
	}
}
