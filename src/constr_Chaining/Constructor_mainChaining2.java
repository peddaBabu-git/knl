package constr_Chaining;

public class Constructor_mainChaining2 {

	public static void main(String[] args) {
		
		Constructor4 c1=new Constructor4("123");
		Constructor4 c2=new Constructor4("124","Poojitha");
		Constructor4 c3=new Constructor4("125","prethi",24);
		Constructor4 c4=new Constructor4("143","Raju",22,80000);
		
		c1.display();
		c2.display();
		c3.display();
		c4.display();
		

	}

}
class Constructor4{
	public String nurseid;
	public String name;
	public int age;
	public double salary;
	
	public Constructor4(String nurseid) {
		this.nurseid=nurseid;
	}
	
	public Constructor4(String nurseid,String name) {
		this.nurseid=nurseid;
		this.name=name;
	}
	public Constructor4(String nurseid,String name,int age) {
		this(nurseid,name);
		this.age=age;
	}
	
	public Constructor4(String nurseid,String name,int age,double salary) {
		this(nurseid,name,age);
		this.salary=salary;
	}
	public void display() {
		System.out.println("Nurseid : "+nurseid);
		System.out.println("Name : "+name);
		System.out.println("Age : "+age);
		System.out.println("Salary : "+salary);
		System.out.println();
	}
	
}
