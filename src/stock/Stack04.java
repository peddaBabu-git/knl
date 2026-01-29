package stock;

import java.util.LinkedList;
import java.util.List;
import java.util.Stack;

public class Stack04 {

	public static void main(String[] args) {
		LinkedList<Integer> ll=new LinkedList<Integer>(List.of(10,20,30,40,50));
		Stack<Integer> stack=new Stack<Integer>();
		for(Integer i : ll)
		{
			stack.push(i);
		}
		ll.clear();
//		for(Integer i : stack)
//		{
//			ll.add(i);
//		}
		int size=stack.size();
		for(int i=1; i<=size;i++)	//or for(int i=1;!stack.isEmpty();i++)
		{
			ll.add(stack.pop());
		}
		System.out.println(ll);

	}

}
