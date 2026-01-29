package basic_prog_practice;

//public class Singleton {
//
//	public static void main(String[] args) {
//		Student s1=Student.getobject(22, "raja");
//		Student s2=Student.getobject(12, "king");
//		
//		System.out.println(s1);
//		System.out.println(s2);
//	}
//}
//
//class Student{
//	private int age;
//	private String name;
//	private static Student createobj; 
//	
//	private Student(int age, String name) {
//		this.age=age;
//		this.name=name;
//	}
//	public static Student getobject(int age, String name) {
//		if(createobj==null)
//		{
//			 createobj=new Student(age, name);
//		}
//		return createobj;
//	}
//	
//	public String toString() {
//		return "Student [ name = "+name+" , age = "+age+" ] ";
//	}
//	
//	
//}








public class Singleton{
	public static void main(String[] args) {
		Employee e1=Employee.getobj(123, "Raja", "JAVA");
		Employee e2=Employee.getobj(1244, "Ra", "VA");
		
		System.out.println(e1);
		System.out.println(e2);
	}
}

class Employee{
	private int empid;
	private String name;
	private String dept;
	private static Employee createobj;
	
	 Employee(int empid,String name,String dept) {
		this.empid=empid;
		this.name=name;
		this.dept=dept;
	}
	
	 public static Employee getobj(int empid, String name, String dept) {
		 if(createobj==null)
		 {
			 createobj=new Employee(empid,name,dept);
		 }
		 return createobj;
	 }
	 
	 public String toString() {
		 return "Employee [ empid = "+empid+" , Nane "+name+" , Dept = "+dept+" ]";
	 }
	
}




























