package constructors;

public class ConsOverloading {

	public static void main(String[] args) {
		Student s1=new Student();
		Student s2=new Student("Raja_bhai",22);
		Student s3=new Student("Pedda babu",23,89.5);
			s1.display();
			s2.display();
			s3.display();
		
	}

}
class Student{
	public String name;
	public int age;
	public double percentage;
	
	public Student() {
		System.out.println("Im a student");
	}
	public Student(String name,int age) {
		this.name=name;
		this.age=age;
		
	}
	public Student(String name,int age,double percentage) {
		this.name=name;
		this.age=age;
		this.percentage=percentage;
	}
	public void display() {
		System.out.println("Name : "+name);
		System.out.println("Age : "+age);
		System.out.println("Percentage : "+percentage);
		System.out.println();
	}
	
	
}
