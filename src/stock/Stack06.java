package stock;

import java.util.Stack;

public class Stack06 {	

	public static void main(String[] args) {
	
		String s=" ( 1 + ( 2 * 3 ) ) ";
		String [] a1=s.trim().split("");
		Stack<Integer> values=new Stack<Integer>();
		Stack<String> ops=new Stack<String>();
		for(String element : a1)
		{
			if(element.equals("("))
			{
				
			}
			else if(element.matches("\\d+"))
			{
				values.push(Integer.parseInt(element));
			}
			else if(element.equals("+")||element.equals("-")||element.equals("*")||element.equals("/"))
			{
				ops.push(element);
			}
			else if(element.equals(")"))
			{
				int b=values.pop();
				int a=values.pop();
				String op=ops.pop();
				int res=0;
				switch(op)
				{
				case "+" : res=a+b; break;
				case "-" : res=a-b; break;
				case "*" : res=a*b; break;
				case "/" : res=a/b; break;
				
				}
				values.push(res);
				
			}
		}
		System.out.println("Answer is : "+values.pop());
	}
}

