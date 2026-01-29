package inner_class;

public class Bankmain1 {

	public static void main(String[] args) {
		BankAccount1 b1=new BankAccount1("kavitha",5000);
		BankAccount1.Transcation1 ob1=b1.new Transcation1("deposit", 1200);
		ob1.process();
		
		BankAccount1.Transcation1 ob2=b1.new Transcation1("withdraw", 4000);
		ob2.process();
		
		BankAccount1.Transcation1 ob3=b1.new Transcation1("withdraw", 7000);
		ob3.process();
	}
}

class BankAccount1{
	private String acchname;
	private double balance;
	
	public BankAccount1(String acchname, double initialbalance) {
		this.acchname=acchname;
		this.balance=initialbalance;
	}
	
	class Transcation1{
		private String type;		//deposit or withdraw
		private double amount;
		
		public Transcation1(String type, double amount) {
			this.type=type;
			this.amount=amount;
		}
		
		public void process() {
			if(type=="deposit")
			{
				System.out.println("Amount "+amount+" is credited to "+acchname+" account");
				//balance=balance+amount;
				balance+=amount;
				System.out.println("Total balance is : "+balance);
				System.out.println("======================================");
				System.out.println();
			}
			else if(type=="withdraw")
			{
				if(amount>balance)
				{
					System.out.println("Insufficient found...!!");
				}
				else
				{
					//balance-=amount;
					balance=balance-amount;
					System.out.println("Withdraw amount is : "+amount);
					System.out.println("Total balance is : "+balance);
					System.out.println("===================================");
					System.out.println();
				}
			}
			
		}
		
	}
}