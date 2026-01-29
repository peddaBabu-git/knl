package final_key_Prog;

public class Modifers_Prog2 {
	
	public static void main(String[] args) {
		
	Manager2 m1=new Manager2(123, "Raja_Bhai", 30000, "development", 2000);
	m1.showManagerdetail();
	System.out.println("Annual Salary : "+m1.calcannusal());
	m1.showcomp();
	
	
	}
}
	
class Employee2{
	private int empid;
	public String empname;
	protected final String companyname="ABC corporation";
	double salary;
	
	public Employee2(int empid,String empname,double salary) {
		this.empid=empid;
		this.empname=empname;
		this.salary=salary;
	}
	public void showempdetails() {
		System.out.println("Empid : "+empid);
		System.out.println("Emp name : "+empname);
		System.out.println("Salary : "+salary);
		System.out.println("Company name is : "+companyname);
	}
	protected double calcannusal() {
		return 12*salary;
	}
	public final void showcompany() {
		System.out.println("Company name is : "+companyname);
	}
}

class Manager2 extends Employee2 {
	
	private String dept;
	public double bonus;
	
	public Manager2(int emp,String empname,double salary,String dept,double bonus) {
		super(emp,empname,salary);
		this.dept=dept;
		this.bonus=bonus;
	}
	public void showManagerdetail() {
		super.showempdetails();
		System.out.println("department : "+dept);
		System.out.println("Bonus : "+bonus);
	}
	public void showcomp() {
		System.out.println("Total compensation is : "+(calcannusal()+bonus));
	}
}
