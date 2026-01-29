package stock;

import java.util.Stack;

public class Stack02 {		//famous question...

	public static void main(String[] args) {
	
		String s="{[()()]}";
		boolean valid=true;
		Stack<Character> stack=new Stack<Character>();
		
		for(int i=0; i<=s.length()-1; i++)
		{
			char ch=s.charAt(i);
			if(ch=='{'|| ch=='['||ch=='(')
			{
				stack.push(ch);
			}
			else {
				if(stack.isEmpty())
				{
					valid=false;
					break;
				}
				char pop=stack.pop();
				if((ch=='}'&& pop!='{')||(ch==']')&&pop!='['||(ch==')'&&pop!='('))
				{
				valid=false;
				break;
				}
			}
		}
		if(valid)
		{
			System.out.println("valid...!!");
		}
		else {
			System.out.println("Invalid...!!");
		}
	}
}
