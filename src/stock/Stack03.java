package stock;

import java.util.Stack;

public class Stack03 {

	public static void main(String[] args) {
		String s="2 3 1 * + 9 -";
		String [] arr=s.trim().split(" ");
		int result=0;
		Stack<Integer> stack=new Stack<Integer>();
		for(String i : arr)
		{
			if(i.equals("+")||i.equals("-")||i.equals("*")||i.equals("/"))
			{
				int b=stack.pop();
				int a=stack.pop();
				switch(i)
				{
				case "+" : result = a+b;break;
				case "-" : result = a-b;break;
				case "*" : result = a*b;break;
				case "/" : result = a/b;break;
				}
				stack.push(result);
			}
			else {
				stack.push(Integer.parseInt(i));
			}
		}
		System.out.println("Answer : "+stack.pop());
	}

}
