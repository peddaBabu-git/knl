package inner_class;					//static nested class

class Example02_outer {
	private static String name="Raja bhai is back";
	
	static class Inner01{
		 void display() {
			System.out.println(name);
		}
		
	}
	
	
	public static void main(String[] args) {
		Example02_outer.Inner01 ob1=new Example02_outer.Inner01();
		ob1.display();

	}
}

