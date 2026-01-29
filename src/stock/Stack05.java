package stock;

import java.util.Stack;

public class Stack05 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}

class MinStack{
	public Stack<Integer> stack;
	public Stack<Integer> minstack;
	
	public MinStack()
	{
		stack=new Stack<Integer>();
		minstack=new Stack<Integer>();
	}
	public void push(Integer obj)
	{
		stack.push(obj);
		if(minstack.isEmpty()||obj<=minstack.peek())
		{
			minstack.push(obj);
		}
	}
	public Integer pop()
	{
		Integer top=stack.pop();
		if(minstack.peek()==top)
		{
			
		}
		return top;
	}
}