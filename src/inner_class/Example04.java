package inner_class;

//public class Example04 {
//
//	interface Person{
//		
//		void speak();
//	}
//	
//	public static void main(String[] args) {
//		Person p1=new Person() {
//			public void speak() {
//				System.out.println("Hlo person im anyonimus");
//			}
//		};
//		p1.speak();
//	}
//}

			//		or


public class Example04{
	interface Outer{
		void speak();
		void run();
	}
	
		public static void main(String[] args) {
			Outer o1=new Outer() 
			{
				public void speak() {
					System.out.println("im anonymous here..!!");
				}
				public void run() {
					System.out.println("run fast");
				}
			};
			o1.speak();
			o1.run();
		}
	}






























