package types_of_inheritance;

public class Single_level_inher1 {

	public static void main(String[] args) {
		Employee02 e1=new Employee02("Raja bhai",1001,30000.0);
		Manager02 m1=new Manager02("vai",1004,22000.0,7000);
		e1.displayinfo();
		System.out.println("Anuual salary : "+e1.getanuualsalary());
		System.out.println();
		m1.displayinfo();
		System.out.println("Anuual salary : "+m1.getanuualsalary());
		System.out.println("Anuual salary and bonus : "+m1.getanuualcompensation());
	}
}

class Employee02{
	public String name;
	public int id;
	public double salary;
	
	public Employee02(String name,int id,double salary) {
		this.name=name;
		this.id=id;
		this.salary=salary;
	}
	public void displayinfo() {
		System.out.println("Name : "+name);
		System.out.println("Id : "+id);
		System.out.println("Salary : "+salary);
		//System.out.println();
	}
	public double getanuualsalary() {
		return 12*salary;
	}
}

class Manager02 extends Employee02{
	public double bonus;
	
	public Manager02(String name,int id,double salary,double bonus) {
		super(name,id,salary);
		this.bonus=bonus;
	}
	public void displayinfo() {
		super.displayinfo();
		System.out.println("Bonus : "+bonus);
	}
	public double getanuualcompensation() {
		return getanuualsalary()+bonus;
	}
	
}