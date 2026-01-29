package inheritance;

public class ThirdquestionHM {

	public static void main(String[] args) {
		SavingAcc s1=new SavingAcc(12345678,"G Pedda Raju",50000,2);
		CurrentAcc c1=new CurrentAcc(23456532,"Janu",40000,300000);
			s1.displayBalance();
			//s1.deposit(5000);
			s1.withdraw(20000);
			s1.deposit(500);
			s1.addintrest();
			s1.displayBalance();
			System.out.println("=============================");
			c1.withdraw(30000);
			c1.deposit(700);
			c1.checkOverdraft();
			c1.displayBalance();
	}
}
class BankAccount{
	public long accnum;
	public String accHname;
	public double balance;
	
	public BankAccount(long accnum,String accHname,double balance) {
		this.accnum=accnum;
		this.accHname=accHname;
		this.balance=balance;
	}
	
	public void deposit(double amount) {
		if(amount>0)
		{	
		System.out.println("Credited amount : "+amount);
		balance=balance+amount;
		System.out.println("Total balance is : "+balance);
		}
		else {
			System.out.println("Insuficient amount...!!");
		}
		System.out.println();
	}
	public void withdraw(double amount) {
		if(balance>amount)
		{
			balance=balance-amount;
			System.out.println("Withdraw amount is : "+amount);
			System.out.println("Successfully amount is withdraw...!!");
			System.out.println("Remaining balance is : "+balance);	
		}
		else {
			System.out.println("Insufficient found...!!");
			System.out.println("check balance...!!");
		}
		System.out.println();
	}
	public void displayBalance() {
		System.out.println("Account number : "+accnum);
		System.out.println("Account Holder Name : "+accHname);
		//System.out.println("Total balance is : "+balance);
	}
}

class SavingAcc extends BankAccount{
	public double intrestrate;
	
	public SavingAcc(long accnum,String accHname,double balance,double intrestrate) {
		super(accnum,accHname,balance);
		this.intrestrate=intrestrate;
	}
	public void addintrest() {
		intrestrate=balance*2*12/100;
		balance=balance+intrestrate;
		System.out.println("One year intrest adding..!!");
		System.out.println("Adding intrestrate is : "+intrestrate);
		System.out.println();
	}
	public void displayBalance() {
		super.displayBalance();
		System.out.println("Current balance is : "+balance);
		System.out.println();
	}
}

class CurrentAcc extends BankAccount{
	public double overdraftlimit;
	
	public CurrentAcc(long accnum,String accHname,double balance,double overdraftlimit) {
		super(accnum,accHname,balance);
		this.overdraftlimit=overdraftlimit;
	}
	public void checkOverdraft() {
		System.out.println("Overdraftlimit : "+overdraftlimit);
		System.out.println("Overdraft amount is : 500000.0");
		System.out.println();
	}
	public void displayBalance() {
		super.displayBalance();
		System.out.println("Current balance is : "+balance);
		System.out.println();
	}
}