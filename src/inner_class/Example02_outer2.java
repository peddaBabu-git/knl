package inner_class;			//multiple nested classes

class Outerclass_01 { 

	static class Innerclass1{
		public void walk() {
			System.out.println("Walk fast...!!");
		}
	}
	class Innerclass2{
		public void show() {
			System.out.println("Show result..!!");
		}
	}
}
public class Example02_outer2 {
		
	public static void main(String[] args) {
		Outerclass_01.Innerclass1 o1=new Outerclass_01.Innerclass1();
		o1.walk();
		
		Outerclass_01 ob1=new Outerclass_01();
		Outerclass_01.Innerclass2 o2=ob1.new Innerclass2();
		o2.show();
	}

}
