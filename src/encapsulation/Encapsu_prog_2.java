package encapsulation;

public class Encapsu_prog_2 {

	public static void main(String[] args) {
		Bankaccount b1=new Bankaccount("1234567",20000.0);
		System.out.println("Acc num : "+b1.getAccnum());
		b1.setAccnum("2340999");
		System.out.println("Acc num : "+b1.getAccnum());
		System.out.println("Balance : "+b1.getBalance());
		b1.deposit(100);
		b1.withdraw(5000);
		
		b1.deposit(-12);
		b1.withdraw(50000);
	}
}

class Bankaccount{
	private String accnum;
	private double balance;
	
	public Bankaccount(String accnum,double balance) {
		this.accnum=accnum;
		this.balance=balance;
	}
	
	public String getAccnum() {
		return accnum;
	}
	public void setAccnum(String newAccnum) {
		this.accnum=newAccnum;
	}
	public double getBalance() {
		return balance;
	}
	public void deposit(double amount) {
		if(amount>0)
		{
		balance=balance+amount;
		System.out.println("Amount is deposit "+amount+" done...!"+" Total is : "+balance);
		}
		else
		{
			System.out.println("Invalid amount...!!");
		}
	}
	public void withdraw(double amount) {
		if(balance>=amount)
		{
			balance=balance-amount;
			System.out.println("Withdraw amount : "+amount+" done...!! ");
			System.out.println("Current balance is : "+balance);
		}
		else
		{
			System.out.println("Insufficient found...!!");
		}
	}
	
	
}