package constructors;

public class Contact_main {

	public static void main(String[] args) {
		Contact3 c1=new Contact3("Pedda babu","9390891146");
			c1.call();
			c1.message("how are u bro..!!");
			c1.rename("Pedda raju");
			System.out.println();
			System.out.println();
			c1.display(); 
	}

}
class Contact3{
	public String contactname;
	public String contactnum;
	
	public Contact3(String contactname,String contactnum) {
		this.contactname=contactname;
		this.contactnum=contactnum;
	}
	public void call() {
		System.out.println("Calling "+contactname);
	}
	public void message(String msg) {
		System.out.println(msg);
		System.out.println("message send to "+contactname);
	}
	public void rename(String newname) {
		System.out.println("Contact name is update successfully from "+contactname+" to "+newname);
		contactname=newname;
	}
	public void display() {
		System.out.println("ContactName : "+contactname);
		System.out.println("Contactnum : "+contactnum);
	}
}