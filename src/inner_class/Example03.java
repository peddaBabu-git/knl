package inner_class;			//method local inner class

class Outer3{
	void mymethod() {
		final String greeting="Good morning...!";
		
		class Inner3{
			void info() {
				System.out.println("Message is : "+greeting);
			}
		}
		Inner3 i1=new Inner3();
		i1.info();
	}
}

public class Example03 {

	public static void main(String[] args) {
		//new Outer3().mymethod();
		Outer3 o1=new Outer3();
		o1.mymethod();
	}
}
