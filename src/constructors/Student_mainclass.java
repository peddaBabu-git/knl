package constructors;

public class Student_mainclass {
	public static void main(String[] args) {
		Student2 s1=new Student2(101,"Raju",22,"A+");
		s1.registercourse("JAVA");
		s1.dropcourse("HTML");
		s1.show();
	}
}
class Student2{
	public long id;
	public String name;
	public int age;
	public String grade;
	public String course;
	
	public Student2(long id,String name,int age,String grade) {
		this.id=id;
		this.name=name;
		this.age=age;
		this.grade=grade;
		
	}
	
	public void registercourse(String course) {
		this.course=course;
		System.out.println("joining the course : "+course);
		
	}
	public void dropcourse(String dropcourse) {
		if(dropcourse.equals(course))
		{
			System.out.println(course+"course is disconnected..!!");
			course=null;
			System.out.println();
		}
		else {
			System.out.println("You have not registered for this course..!!");
			System.out.println();
		}
	}
		public void show() {
			System.out.println("Student Id : "+id);
			System.out.println("Name : "+name);
			System.out.println("Age : "+age);
			System.out.println("Grade : "+grade);
			System.out.println("Course : "+course);
		}
		
	}

