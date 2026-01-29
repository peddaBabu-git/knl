package constructors;

public class Contact {
	public String name;
	public String contactnum;
	public static String nationality="indian";
	public String bloodgroup;
	
	public static void main(String[] args) {
		Contact c1=new Contact("raju","93908911","o+ve");
		Contact c2=new Contact("rekha","93908945","o-ve");
		Contact c3=new Contact("chand","88971681","AB+ve");
		Contact c4=new Contact("mallika","11459809","B-ve");
		c1.display();
		System.out.println();
		c2.display();
		System.out.println();
		c3.display();
		System.out.println();
		c4.display();
		

	}
	public Contact(String name,String contactnum,String bloodgroup ) {
		this.name=name;
		this.contactnum=contactnum;
		this.bloodgroup=bloodgroup;
	}
	public void display() {
		System.out.println("name : "+name);
		System.out.println("contactnum : "+contactnum);
		System.out.println("nationality : "+nationality);
		System.out.println("bloodgroup : "+bloodgroup);
	}

}
