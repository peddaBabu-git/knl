package object_class;

public class Student06 implements Cloneable {
	
	String name;
	int age;

	public static void main(String[] args) {
		Student06 s1=new Student06();
		
		s1.name="Raju bhai";
		s1.age=22;
		
		System.out.print(s1.name);
		System.out.println(" "+s1.age);
		
		try {
			Student06 s2=(Student06)s1.clone();
			
			System.out.print(s2.name);
			System.out.println(" "+s2.age);
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
	}
}

