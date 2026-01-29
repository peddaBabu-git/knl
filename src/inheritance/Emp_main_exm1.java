package inheritance;

public class Emp_main_exm1 {

	public static void main(String[] args) {
		Developer d1=new Developer(101,"Raja bhai",50000,40,"JAVA");
		Tester t1=new Tester(102,"vaish",35000,10,"TESTER");
		d1.startproject();
		d1.finishproject();
		d1.deadline(30);
		
		System.out.println();
		t1.startproject();
		t1.finishproject();
		t1.deadline(6);
		System.out.println();
		
		d1.display();
		System.out.println();
		t1.display();
	}
}
class Employee{
	public int empid;
	public String empname;
	public double salary;
	public int numofdays;
	
	public Employee(int empid,String empname,double salary,int numofdays) {
		this.empid=empid;
		this.empname=empname;
		this.salary=salary;
		this.numofdays=numofdays;
		
	}
	
	public void startproject() {
		System.out.println("project has been started");
	}
	public void finishproject() {
		System.out.println("project has been finished");
	}
	public void deadline(int numofdayscomp) {
		System.out.println("number of days remaining : "+(numofdays-numofdayscomp));
	}
	public void display() {
		System.out.println("empid : "+empid);
		System.out.println("empname : "+empname);
		System.out.println("salary : "+salary);
		System.out.println("numofdays : "+numofdays);
		//System.out.println("language : "+language);
		//System.out.println("jobrole : "+jobrole);
	}
}

class Developer extends Employee{
	public String language;
	
	public Developer(int empid,String empname,double salary,int numofdays,String language) {
		super(empid,empname,salary,numofdays);
		this.language=language;
	}
	
	public void display() {
		super.display();
		System.out.println("language : "+language);
	}
}

class Tester extends Employee{
	public String jobrole;
	
	public Tester(int empid,String empname,double salary,int numofdays,String jobrole) {
		super(empid,empname,salary,numofdays);
		this.jobrole=jobrole;
	}
	public void display() {
		super.display();
		System.out.println("jobrole : "+jobrole);
	}
}