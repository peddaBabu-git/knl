package object_class;

public class Student1 {			//toString methods...

	public static void main(String[] args) {
		Student s1=new Student(20, "raj");
		Student s2=new Student(22, "Raju");
		
		System.out.println(s1);
		System.out.println(s2);
	}
}

class Student{
	public int age;
	public String name;
	
	public Student(int age, String name) {
		this.age=age;
		this.name=name;
	}

	public String toString() {
		return "student [Name = "+name+", Age = "+age+" ] ";
	}
	
	
}