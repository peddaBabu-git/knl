package inner_class;

public class Bankmain {

	public static void main(String[] args) {
		
		Bankaccount b1=new Bankaccount("Raju", 1000);
		Bankaccount.Transaction t1=b1.new Transaction("deposit",500);
		t1.process();
		Bankaccount.Transaction t2=b1.new Transaction("withdraw",700);
		t2.process();
		
	}
}

class Bankaccount{
	private String acchname;
	private double balance;
	
	public Bankaccount(String name, double initialbalance) {
		this.acchname=name;
		this.balance=initialbalance;
	}
	
		class Transaction{
			private String type;
			private double amount;
			
			public Transaction(String type, double amount) {
				this.type=type;
				this.amount=amount;
			}
			void process() {
				if(type.equals("deposit"))
				{
					System.out.println("Deposit : "+amount);
					balance+=amount;
					System.out.println("Total balance : "+balance);
				}
				else if(type.equals("withdraw"))
				{
					if(amount>balance)
					{
						System.out.println("Insufficient found..!!");
					}
					else
					{
						System.out.println("Withdraw amount is : "+amount);
						balance-=amount;
						System.out.println("Total balance is : "+balance);
					}
				}
			}
		}
}
