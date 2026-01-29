package polymorphism;

public class RunTime_polymar2 {

	public static void main(String[] args) {
		Employee e1=new FullTimeEmp("222k5a0206","Pedda raju",60000.0,12000.0);
		Employee e2=new PartTimeEmp("212k5a0208","Rebal star",4000.0,10);
		//System.out.println(e1.calculatesal());
		e1.displayempinfo();
		System.out.println();
		
		e2.displayempinfo();
		System.out.println("Total amount : "+e2.calculatesal());
		
		
	}
}

class Employee{
	String empid;
	String name;
	
	public Employee(String empid,String name) {
		this.empid=empid;
		this.name=name;
	}
	
	public double calculatesal() {
		return 1000.0;
	}
	public void displayempinfo() {
		System.out.println("Emp id : "+empid);
		System.out.println("Name : "+name);
		System.out.println("Salary : "+calculatesal());
	}
	
}

class FullTimeEmp extends Employee{
	double monthsal;
	double bonus;
	
	public FullTimeEmp(String empid,String name,double monthsal,double bonus) {
		super(empid,name);
		this.monthsal=monthsal;
		this.bonus=bonus;
	}
	public double calculatesal() {
		return monthsal+bonus;
	}
	public void displayempinfo() {
		//displayempinfo();
		System.out.println("Emp id : "+empid);
		System.out.println("emp name : "+name);
		System.out.println("Month Salary : "+monthsal);
		System.out.println("Bonus : "+bonus);
		System.out.println("Monthly sal & bonus : "+calculatesal());
	}
	
}

class PartTimeEmp extends Employee{
	
	double hourlyrate;
	int hoursworks;
	
	public PartTimeEmp(String empid,String name,double hourlyrate,int hoursworks) {
		super(empid,name);
		this.hourlyrate=hourlyrate;
		this.hoursworks=hoursworks;
		
	}
	public double calculatesal() {
		return hourlyrate * hoursworks;
	}
	
	
}



















