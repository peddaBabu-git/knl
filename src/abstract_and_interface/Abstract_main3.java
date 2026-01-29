package abstract_and_interface;

public class Abstract_main3 {

	public static void main(String[] args) {
		paymentprocessor p1=PaymentHelper.getpaymentprocessor("king");
			p1.paypalpayment();
	}
}

interface paymentprocessor{
	void paypalpayment();
}

class CreditcardPayment implements paymentprocessor{
	
	public void paypalpayment() {
		System.out.println("Amount is paid successfully...!!");
	}
}

class PaymentHelper{
	
	public static paymentprocessor getpaymentprocessor(String type) {
		System.out.println("this type is : "+type);
		paymentprocessor p1=new CreditcardPayment();		
		return p1;
	}
}




















