package encapsulation;

public class Encapsu_prog_1 {

	public static void main(String[] args) {
		Person3 p1=new Person3("Raja bhai",22,"Ammerpet hyd");
		System.out.println("Name : "+p1.getName());
		p1.setName("Pedda raju");
		System.out.println("Name : "+p1.getName());
		System.out.println();
		System.out.println("Address : "+p1.getAddress());
		p1.setAddress("Kammarachedu");
		System.out.println("Address : "+p1.getAddress());

	}
}

class Person3 {
	private String name;
	private int age;
	private String address;
	
	public Person3(String name,int age,String address) {
		this.name=name;
		this.age=age;
		this.address=address;
	}
	public String getName() {
		return name;
	}
	public void setName(String newname) {
		this.name=newname;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int newage) {
		if(newage>=0 && newage<=100)
		{
			age=newage;
		}
		else
		{
			System.out.println("Enter valid age...!!");
		}
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String newaddress) {
		this.address=newaddress;
	}
	
}

