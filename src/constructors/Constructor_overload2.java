package constructors;

public class Constructor_overload2 {

	public static void main(String[] args) {
		Employee e1=new Employee();
		Employee e2=new Employee(122,"raju");
		Employee e3=new Employee(111,"raja bhai","Software");
		Employee e4=new Employee(333,"king","Software");
			e1.display();
			e2.display();
			e3.display();
			e4.display();
		
	}
}

class Employee {
	public int empid;
	public String name;
	public String dept;
	public String company="infosys";
	
	public Employee() {
		System.out.println("No pera constructor");
	}
	public Employee(int empid,String name) {
		this.empid=empid;
		this.name=name;
	}
	public Employee(int empid,String name,String dept) {
		this.empid=empid;
		this.name=name;
		this.dept=dept;
	}
	
	public void display() {
		System.out.println("empid : "+empid);
		System.out.println("name : "+name);
		System.out.println("dept : "+dept);
		System.out.println("company : "+company);
		System.out.println();
		System.out.println();
	}


}
