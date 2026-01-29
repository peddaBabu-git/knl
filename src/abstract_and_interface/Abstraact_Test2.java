package abstract_and_interface;

public class Abstraact_Test2 {				//client

	public static void main(String[] args) {
		PaymentProcessor p1=Helperclass001.getobject();
		p1.initialpayment(25000.0);
		System.out.println(p1.validatepaymentdetail("000XXX", "credit_card"));
		p1.completepayment();
		
		
		//System.out.println(p1.getcardHname());		//error because it is upcasting..convert downcast...!!
		//Creditcardprocessor d1=(Creditcardprocessor) p1;
		
		System.out.println(((Creditcardprocessor) p1).getcardHname());		//down casting..!!
		
	}
}

interface PaymentProcessor{
	
	void initialpayment(double amount);
	boolean validatepaymentdetail(String accountid, String paymentmethod);
	void completepayment();
	
}

class Creditcardprocessor implements PaymentProcessor{
	
	private String cardnum;
	private String cardHname;
	
	public Creditcardprocessor(String cardnum, String cardHname) {
		this.cardnum=cardnum;
		this.cardHname=cardHname;
	}
	
	public boolean validatepaymentdetail(String accountid, String paymentmethod) {
		System.out.println("accountid : "+accountid);
		System.out.println("paymentmethod : "+paymentmethod);
		return true;
	}
	
	public void initialpayment(double amount) {
		System.out.println("Start the Creditcardprocessor payment of "+amount+"...!!");
	}
	
	public void completepayment() {
		System.out.println("Finished the payment process...!!");
	}
	
	public String getcardHname() {
		return cardHname;
	}
}

class BankTransforProcess implements PaymentProcessor{
	
	private String bankaccid;
	private String bankname;
	
	public BankTransforProcess(String bankaccid, String bankname) {
		this.bankaccid=bankaccid;
		this.bankname=bankname;
	}
	
	public boolean validatepaymentdetail(String accountid, String paymentmethod) {
		System.out.println("accountid : "+accountid);
		System.out.println("paymentmethod : "+paymentmethod);
		return true;
	}
	
	public void initialpayment(double amount) {
		System.out.println("Start the "+bankname+" payment of "+amount+"...!!");
	}
	
	public void completepayment() {
		System.out.println("Finished the "+bankname+" payment process");
	}
	
	public String getbankname() {
		return bankname;
	}
	
}
class Helperclass001{				//helperclass
	public static PaymentProcessor getobject() {
		PaymentProcessor ob1=new Creditcardprocessor("123XXX", "Online_payment");		//upcasting
		PaymentProcessor ob2=new BankTransforProcess("456XXX", "Bank_payment");			//upcasting
		return ob1;
	}
	
	
	
}

























