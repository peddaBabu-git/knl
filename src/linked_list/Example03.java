package linked_list;

import java.util.LinkedList;
import java.util.List;

public class Example03 {

	public static void main(String[] args) {
		LinkedList<Integer> ll=new LinkedList<Integer>(List.of(10,20,30,40,30,20,10));
		
		int x=0;
		int y=ll.size()-1;
		boolean palin=true;
		while(x<y)
		{
//			int left=ll.get(x);
//			int right=ll.get(y);
//			ll.set(x, right);
//			ll.set(y, left);                 
			if(ll.get(x)!=ll.get(y))
			{
				palin=false;
				break;
			}
			x++;
			y--;
		}
		if(palin)
		{
			System.out.println("palindrome..!!");
		}
		else
		{
			System.out.println("not palindrome...!!");
		}
	}

}
