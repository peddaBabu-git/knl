package object_class;

public class Trimtosize {

	public static void main(String[] args) {
		StringBuilder sb=new StringBuilder(50);
		System.out.println("Default capacity : "+sb.capacity());
		sb.append("Hello world..!");
		System.out.println("After append capacity : "+sb.capacity());
		sb.trimToSize();
		System.out.println("After trimToSize : "+sb.capacity());
		
	}
}

