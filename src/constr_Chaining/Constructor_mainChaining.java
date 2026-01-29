package constr_Chaining;

public class Constructor_mainChaining {

	public static void main(String[] args) {
		Constructor c1=new Constructor("Raju",22);
		Constructor c2=new Constructor("Raju bhai",23,85);
		Constructor c3=new Constructor("vaish",22,82,"hyderadad");
			c1.display();
			System.out.println();
			c2.display();
			System.out.println();
			c3.display();
			System.out.println();
			
	}

}
class Constructor{
	public String name;
	public int age;
	public double percentage;
	public String city;
	
public Constructor(String name,int age) {
	this.name=name;
	this.age=age;
}
public Constructor(String name,int age,double percentage) {
	this(name,age);
	this.percentage=percentage;
}
public Constructor(String name,int age,double percentage,String city) {
	this(name,age,percentage);
	this.city=city;
}
public void display() {
	System.out.println("Name : "+name);
	System.out.println("Age : "+age);
	System.out.println("Percentage : "+percentage);
	System.out.println("City : "+city);
}
}
