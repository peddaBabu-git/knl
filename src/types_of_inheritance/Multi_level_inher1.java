package types_of_inheritance;

public class Multi_level_inher1 {
	
	public static void main(String[] args) {
		Engineer e1=new Engineer("Raju",22,102,"Software");
		e1.showengineerinfo();
//		Employee03 e2=new Employee03("vais",21,104);
//		e2.showempinfo();
//		Person p1=new Person("usss",23);
//		p1.showpersoninfo();
	}
}
class Person{
	public String name;
	public int age;
	
	public Person(String name,int age) {
		this.name=name;
		this.age=age;
	}
	public void showpersoninfo() {
		System.out.println("Name : "+name);
		System.out.println("Age : "+age);
		
	}
}
class Employee03 extends Person{
	public int empid;
	
	public Employee03(String name,int age,int empid) {
		super(name,age);
		this.empid=empid;
	}
	public void showempinfo(){
		showpersoninfo();				//(or) super.showpersoninfo();
		System.out.println("Empid : "+empid);
		
	}
}
class Engineer extends Employee03{
	public String specification;
	
	public Engineer(String name,int age,int empid,String specification) {
		super(name,age,empid);
		this.specification=specification;
	}
	public void showengineerinfo() {
		showempinfo();
		System.out.println("specification : "+specification);
		System.out.println();
	}
}
