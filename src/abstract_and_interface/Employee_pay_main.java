package abstract_and_interface;

public class Employee_pay_main {

	public static void main(String[] args) {
		CommissionEmployee c1=new CommissionEmployee("18042ee008", "Gadige pedda raju.",60000.0, 10.0, 35.0);
		c1.empinfo();
		System.out.println("Total salary : "+c1.calculatepay());
		System.out.println("Total sales : "+c1.gettotalsales());
		System.out.println("Totl commission rate : "+c1.getcommissionrate());
		System.out.println();
		
		c1.settotalsales(45);
		System.out.println("Total sales : "+c1.gettotalsales());
		c1.setcommissionrate(50);
		System.out.println("Totl commission rate : "+c1.getcommissionrate());
		System.out.println(" Update total sal : "+c1.calculatepay());

	}
}

abstract class Employee{
	protected String empid;
	protected String name;
	protected double  basesalary;
	
	public Employee(String empid,String name,double basesalary) {
		this.empid=empid;
		this.name=name;
		this.basesalary=basesalary;
	}
	
	abstract double calculatepay();
	
	public void empinfo() {
		System.out.println("Empid : "+empid);
		System.out.println("Name : "+name);
		System.out.println("Base Salary : "+basesalary);
	}
	
}

class CommissionEmployee extends Employee {
	private double commissionrate;
	private double totalsales;
	
	public CommissionEmployee(String empid,String name,double basesalary,double commissionrate,double totalsales) {
		super(empid,name,basesalary);
		this.commissionrate=commissionrate;
		this.totalsales=totalsales;
	}
	
	public double calculatepay() {
		return basesalary + (commissionrate * totalsales);
	}
	
	public double getcommissionrate() {
		return commissionrate;
	}
	public void setcommissionrate(double rate) {
		commissionrate=rate;
	}
	public double gettotalsales() {
		return totalsales;
	}
	public void settotalsales(double sales) {
		totalsales=sales;
	}
	
}



















