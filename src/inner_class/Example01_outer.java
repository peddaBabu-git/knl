package inner_class;

public class Example01_outer {			//inner class or non-static nested class
	private String name="Raja bhai";
	private int age=22;
	
	
	class Inner{
		
		void display() {
			System.out.println("Name : "+name+", Age : "+age);
		}
	}

	public static void main(String[] args) {
		Example01_outer e1=new Example01_outer();
		Example01_outer.Inner ob1=e1.new Inner();
		ob1.display();

	}
}
