package object_class;

public class Student04 {

	public static void main(String[] args) {
//		Animal ob1 = new Animal();
//				Class ob2 = ob1.getClass();
//				System.out.println(System.out.getClass().getName());
		
		Object s = new String("Hi");
        Object i= new Integer(19);
        Class c = s.getClass();
        Class d= i.getClass();
        //for the String
        System.out.println("Class of Object s is : " + c.getName());
        //for the integer
         System.out.println("Class of Object i is : " + d.getName());

	}
}
class Animal{
	
}
