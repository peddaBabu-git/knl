package abstract_and_interface;

public class Abstraact_Test3 {				//client

	public static void main(String[] args) {
		Notifier n3=Helper.getobj();
		
		System.out.println(n3.configure("success"));
		n3.sendNotification("whatsapp msg");
		System.out.println(n3.getNotification());
		
		System.out.println(((EmailNotification) n3).getSenderEmail()); 		//downcasting
	}
}

interface Notifier{
	
	void sendNotification(String message);
	boolean configure(String config);
	String getNotification();	
}

class EmailNotification implements Notifier{
	
	private String emailserver;
	private String senderemail;
	
	public EmailNotification(String emailserver, String senderemail) {
		this.emailserver=emailserver;
		this.senderemail=senderemail;
	}
	
	public boolean configure(String config) {
		System.out.println("EmailNotification Configure is "+config);
		return true;
	}
	public void sendNotification(String message) {
		System.out.println("EmailNotification sendNotification message is "+message);
	}
	public String getNotification() {
		return "SMS msg";
	}
	public String getSenderEmail() {
		return senderemail;
	}
}

class SMSNotifier implements Notifier{
	private String smsgateway;
	private String sendernum;
	
	public SMSNotifier(String smsgateway, String sendernum) {
		this.smsgateway=smsgateway;
		this.sendernum=sendernum;
	}
	public boolean configure(String config) {
		System.out.println("SMSNotifier configure is success "+config);
		return true;
	}
	public void sendNotification(String message) {
		System.out.println("SMSNotifier sendNotification message is "+message);
	}
	public String getNotification() {
		return smsgateway;
	}
	public String getsendernum() {
		return sendernum;
	}	
}

class Helper{
	public static Notifier getobj() {
		Notifier n1=new EmailNotification("google_mail", "Sended _mail");
		Notifier n2=new SMSNotifier("SMS_msg", "88971681");
		return n1;
	}
	
}













