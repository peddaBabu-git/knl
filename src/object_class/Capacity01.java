package object_class;

public class Capacity01 {
	public static void main(String[]args) {
		StringBuilder sb=new StringBuilder();
		System.out.println(sb.capacity());
		
		sb.append("Hello raja bhai");
		System.out.println(sb.capacity());
		
		sb.append("xyz");
		System.out.println(sb.capacity());
		
	}

}
