package encapsulation;

public class Encapsu_prog_3 {

	public static void main(String[] args) {
		Employee e1=new Employee("222k5a0206","Raju_Bhai",50000,"JAVA developer");
		System.out.println("Empid : "+e1.getEmpid());
		e1.setEmpid("222k5a00006");
		System.out.println("Empid : "+e1.getEmpid());
		System.out.println("Salary : "+e1.getSalary());
		e1.setSalary(1000);
		System.out.println("Salary : "+e1.getSalary());
		
	}
}

class Employee{
	
	private String  empid;
	private String name;
	private double salary;
	private String dept;
	
	public Employee(String empid,String name,double salary,String dept) {
		this.empid=empid;
		this.name=name;
		this.salary=salary;
		this.dept=dept;
	}
	public String getEmpid() {
		return empid;
	}
	public void setEmpid(String empid) {
		this.empid=empid;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name=name;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double newsalary) {
		if(newsalary>0)
		{
			salary=newsalary;
			System.out.println("Pasitive salary is : "+salary);
		}
		else
		{
			System.out.println("Negative salary is not reduired...!!");
		}
	}
	public String getDept() {
		return dept;
	}
	public void setDept(String Dept)
	{
		dept=Dept;
	}
	
	
	
}














