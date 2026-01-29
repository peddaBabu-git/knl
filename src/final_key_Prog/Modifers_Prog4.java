package final_key_Prog;

public class Modifers_Prog4 {

	public static void main(String[] args) {
		Student s1=new Student("Raja_bhai",22,"I dont know",6.1,"123455","JAVA");
		s1.showstudinfo();
		System.out.println("SSN : "+s1.getSSN());
		s1.birthandwel();
	}
}

class Person{
	public String name;
	protected int age;
	private final String ssn;
	double height;
	
	public Person(String name,int age,String ssn,double height) {
		this.name=name;
		this.age=age;
		this.ssn=ssn;
		this.height=height;
	}
	public void showpersoninfo() {
		System.out.println("Name : "+name);
		System.out.println("Age : "+age);
		System.out.println("Height : "+height);
		//System.out.println("ssn : "+ssn);
	}
	public final String getSSN() {
		return ssn;
	}
	protected void celebirth() {
		age=age+1;
		System.out.println("Age is incresead...!"+" Age : "+age);
	}
}

class Student extends Person{
	private String studentid;
	public String course;
	
	public Student(String name,int age,String ssn,double height,String studentid,String course) {
		super(name,age,ssn,height);
		this.studentid=studentid;
		this.course=course;
	}
	public void showstudinfo() {
		super.showpersoninfo();
		System.out.println("Studentid : "+studentid);
		System.out.println("course : "+course);
	}
	public void birthandwel() {
		celebirth();
		System.out.println("Welcome to new "+age+" years Students...!!");
	}
}






