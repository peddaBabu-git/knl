package object_class;

public class ensureCapacity {

	public static void main(String[] args) {
		StringBuilder sb=new StringBuilder();
		System.out.println("Default capacity : "+sb.capacity());
		
		sb.ensureCapacity(50);
		System.out.println("After ensurecapacity(50) : "+sb.capacity());
		
		sb.ensureCapacity(30);
		System.out.println("after ensurecapacity(30) : "+sb.capacity());
	}
}
