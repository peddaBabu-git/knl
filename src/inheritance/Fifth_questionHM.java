package inheritance;

public class Fifth_questionHM {

	public static void main(String[] args) {
		Salesperson s1=new Salesperson("Raja bhai",101,60000,30,10);
		s1.increment(45);
		s1.leave(5);
		s1.makeSale(8000);
		s1.calcucommision();
		s1.workstatus();
		System.out.println();
		
		Supporstaff s2=new Supporstaff("vai",102,35000,"A","ticket collector");
				s2.handleticket();
				s2.report();
				s2.leave(2);
				s2.workstatus();
		
	}
}
class Employee01{
	public String name;
	public long id;
	public double salary;
	
	public Employee01(String name,long id,double salary) {
		this.name=name;
		this.id=id;
		this.salary=salary;
	}
	public void increment(double percentage) {
		//double amount;
		salary=salary*(percentage/100);
		System.out.println(salary+" incremented...!!");
	}
	public void leave(int days) {
		System.out.println("this months your leaves : "+days);
	}
	public void workstatus() {
		System.out.println("Work has been completed...!!");
	}
}

class Salesperson extends Employee01{
	public int totalsales;
	public double commisionrate;
	
	public Salesperson(String name,long id,double salary,int totalsales,double commisionrate) {
		super(name,id,salary);
		this.totalsales=totalsales;
		this.commisionrate=commisionrate;
	}
	public void makeSale(double amount) {
		System.out.println("Make sales amount is : "+amount);
	}
	public void calcucommision() {
		System.out.println("Calculate commision : "+(totalsales*commisionrate));
	}
}

class Supporstaff extends Employee01{
		public String shift;
		public String tickethandle;
		
		public Supporstaff(String name,long id,double salary,String shift,String tickethandle) {
		super(name,id,salary);
		this.shift=shift;
		this.tickethandle=tickethandle;
		}
		public void handleticket() {
			System.out.println("A man have Handle ticket ");
		}
		public void report() {
			System.out.println("MAn is reported...!!");
		}
}
