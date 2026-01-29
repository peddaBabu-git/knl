package type_casting;

public class Employee_main {

	public static void main(String[] args) {
		
		Employee e1=new Employee("Raju",50000);
		//e1.showdetails();
		Employee e2=new Manager("kumar",34500,8);
		e1.showdetails();
		e2.showdetails();
		Manager m=(Manager)e2;
		m.conductmeeting();
		
		
	}
}

class Employee{
	public String name;
	public double salary;
	
	public Employee(String name,double salary) {
		this.name=name;
		this.salary=salary;
	}
	
	public void showdetails() {
		System.out.println("Employee : "+name);
		System.out.println("Salary : "+salary);
		
	}
}

class Manager extends Employee{
	public int teamsize;
	
	public Manager(String name,double salary,int teamsize) {
		super(name,salary);
		this.teamsize=teamsize;
	}
	
	public void showdetails() {
		System.out.println("Manager : "+name);
		System.out.println("Salary : "+salary);
		System.out.println("Team size : "+teamsize);
		
	}
	public void conductmeeting() {
		System.out.println("Manager : "+name+" is a conducting a meeting with team of size "+teamsize);
		
	}

}


















