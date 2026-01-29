package object_class;

public class InsertDemo {		//insert 

	public static void main(String[] args) {
		StringBuilder sb=new StringBuilder("Hello world..!");
		System.out.println("without insert : "+sb);
		
		sb.insert(5, " love you ");
		System.out.println("with insert : "+sb);
	}

}
