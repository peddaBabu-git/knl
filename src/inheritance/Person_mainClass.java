package inheritance;

public class Person_mainClass {

	public static void main(String[] args) {
		Student s1=new Student("Raju",22,"Male","222k5a0206","JAVA fullstack","A++");
		Teacher t1=new Teacher("vai",21,"female","JAVA",25000,3);
		s1.getinfo();
		s1.eat();
		s1.sleep(7);
		s1.study(8);
		s1.attendclass();
		System.out.println();
		//System.out.println(s1.studentid);
		t1.getinfo();
		t1.eat();
		t1.sleep(9);
		t1.teachclass(); 
		t1.evastud(s1);
	}
}

class Person{
	public String name;
	public int age;
	public String gender;
	
	public Person(String name,int age,String gender) {
		this.name=name;
		this.age=age;
		this.gender=gender;
	}
	
	public void eat() {
		System.out.println("Eating food completed...!!");
	}
	public void sleep(int hour) {
		System.out.println(hour+" hours sleeeping");
	}
	public void getinfo() {
		System.out.println("Name : "+name);
		System.out.println("Age : "+age);
		System.out.println("Gender : "+gender);
	}
}

class Student extends Person{
	public String studentid;
	public String course;
	public String grade;
	
	public Student(String name,int age,String gender,String studentid,String course,String grade) {
		super(name,age,gender);
		this.studentid=studentid;
		this.course=course;
		this.grade=grade;
		
	}
	
	public void study(int hour) {
		System.out.println("Daily studying "+hour+" hours..!");
	}
	public void attendclass() {
		System.out.println("Daily attending classes...!");
	}
	public void getinfo() {
		super.getinfo();
		System.out.println("Studentid : "+studentid);
		System.out.println("Course : "+course);
		System.out.println("Grade : "+grade);
		System.out.println();
	}
}

class Teacher extends Person{
	public String subject;
	public double salary;
	public int yearsofexp;
	
	public Teacher(String name,int age,String gender,String subject,double salary,int yearsofexp) {
		super(name,age,gender);
		this.subject=subject;
		this.salary=salary;
		this.yearsofexp=yearsofexp;
	}
	
	public void teachclass() {
		System.out.println("Sir teaches "+subject);
	}
	public void evastud(Student s) {
		System.out.println("I dont know but im writing");
	}
	public void getinfo() {
		super.getinfo();
		System.out.println("subject : "+subject);
		System.out.println("salary : "+salary);
		System.out.println("yearsofexp : "+yearsofexp);
		System.out.println();
	}
}

