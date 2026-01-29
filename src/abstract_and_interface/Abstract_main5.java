package abstract_and_interface;

public class Abstract_main5 {			//client

	public static void main(String[] args) {
		Employee1 e1=Employeefactory.getemployee("Developer", "Raja...bhai");
		e1.salary();	
		
	}
}

interface Employee1{
	public void salary();
}

class Fulltimeemployee implements Employee1{
	public void salary() {
		System.out.println("Your full time employee..you have a annual salary...!!");
	}
}

class Parttimeemployee implements Employee1{
	
	public void salary() {
		System.out.println("Your a part time employee... you have a limited salary...!!");
	}
}

class Employeefactory{				//helperclass
	
	public static Employee1 getemployee(String type, String name) {
		System.out.println("Type : "+type+" Name : "+name);
		Employee1 e1=new Fulltimeemployee();
		Employee1 e2=new Parttimeemployee();
		return e1;
		
	}
	
}