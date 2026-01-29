package exception;

public class BankAccountmain {

	public static void main(String[] args) {
		try
		{
		InsufficientFundsException i1=new InsufficientFundsException(5000.0);
			i1.withdraw(66000);
		}
		catch(InsufficientFundsException e) 
		{
//			System.out.println("Attempted to withdraw "+amount+" InsufficientFunds ");
//			System.out.println("Try to withdraw "+balance-1000);
		}
	}
}

class InsufficientFundsException extends RuntimeException{
	private double balance;

	
	public InsufficientFundsException(double initialBalance)
	{
		this.balance=initialBalance;
	}
	
	public void withdraw(double amount) throws InsufficientFundsException{
		if(amount>balance)
		{
			System.out.println("Attempted to withdraw "+amount+" Insufficient Funds ");
			System.out.println("Try to withdraw "+ (balance-1000));
			throw new InsufficientFundsException(amount);
		}
		else
		{
			balance=balance-amount;
			System.out.println("Withdraw amount is : "+amount);
			System.out.println("Total balance : "+balance);
		}
	}
}