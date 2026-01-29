package stock;

import java.util.List;
import java.util.Stack;

public class Stack01 {

	public static void main(String[] args) {

		String s="hello";
		Stack<Character> stack=new Stack<Character>();
		for(Character ch : s.toCharArray())
		{
			stack.push(ch);
		}
		StringBuilder sb=new StringBuilder();
		while(!stack.isEmpty())
		{
			sb.append(stack.pop());
		}
		System.out.println(sb);
		
	}

}
