package final_key_Prog;

public class Modifers_Prog1 {

	public static void main(String[] args) {
		SavingsAccount s1=new SavingsAccount("12345","Raja",10000,2);
			s1.displaysavaccinfo();
//			s1.deposite(1000);
//			s1.withdraw(11000);
			System.out.println("Get balance is : "+s1.getbalance());
			s1.applyintrest();
	}
}
class BankAccount{
	
	private String accnum;
	protected String acchname;
	public double balance;
	public final double min_balance=1000.0;
	
	public BankAccount(String accnum,String acchname,double balance) {
		this.accnum=accnum;
		this.acchname=acchname;
		this.balance=balance;
	}
	public void deposite(double amount) {
		if(amount>0)
		{
		balance=balance+amount;
		System.out.println("deposite "+amount+" is done...! "+" Balance is : "+balance);
		}
		else {
			System.out.println("Invalid amount...!");
		}
	}
	public void withdraw(double amount) {
		if(amount>=(balance-min_balance))
		{
			System.out.println("Insufficient found...!!");
		}
		else {
			balance=balance-amount;
			System.out.println("Amount is withdraw "+amount+" Current balance is : "+balance);
		}
		
	}
	public final void displayaccinfo() {
		System.out.println("Account Number : "+accnum);
		System.out.println("AccHolderNmae : "+acchname);
		System.out.println("Balance : "+balance);
	}
	protected double getbalance() {
		return balance;
	}
	
}

class SavingsAccount extends BankAccount{
	
	private double intrestrate;
	public final String acctype="savings";
	
	public SavingsAccount(String accnum,String acchname,double balance,double intrestrate) {
		super(accnum,acchname,balance);
		this.intrestrate=intrestrate;
		
	}
	public void applyintrest() {
		double si=(balance*12*intrestrate)/100;
		System.out.println("Simple intrest is : "+si);
		balance=si+balance;
		System.out.println("Total amount is : "+balance);
	}
	public void displaysavaccinfo() {
		
		super.displayaccinfo();
		System.out.println("Intrest rate : "+intrestrate);
		System.out.println("Account type : "+acctype);
		
	}
	
}















