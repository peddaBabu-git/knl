package constructors;

public class Contact_main1 {

	public static void main(String[] args) {
		Contact1 c1=new Contact1("Raju","123456789","O+ve");
		Contact1 c2=new Contact1("Raja Bhai","23456789","O-ve");
		Contact1 c3=new Contact1("Pedda Babu","34567890","A+ve");
		Contact1 c4=new Contact1("Pedda Raju","456789012","A-ve");
			c1.display();
			c1.line();
			c2.display();
			c2.line();
			c3.display();
			c3.line();
			c4.display();
	}

}
class Contact1{
	public String name;
	public String contactnum;
	public static String nationality="India";
	public String bloodgrup;
	
	public Contact1(String name,String contactnum,String bloodgrup) {
		this.name=name;
		this.contactnum=contactnum;
		this.bloodgrup=bloodgrup;
		
	}
	public void display() {
		System.out.println("Name : "+name);
		System.out.println("Contactnum : "+contactnum);
		System.out.println("Nationality : "+nationality);
		System.out.println("Bloodgroup : "+bloodgrup);
	}
	public void line() {
		System.out.println("================================");
	}
	
}
