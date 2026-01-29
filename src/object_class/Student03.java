package object_class;

public class Student03 {

	public static void main(String[] args) {
		A ob1=new A(10);
		A ob2=new A(10);
		
		System.out.println(ob1.hashCode());
		System.out.println(ob2.hashCode());

	}
}

class A{
	public int i;
	
	public A(int i)
	{
		this.i=i;
	}
	
//	public boolean equals(A obj) 
//	{
//		return this.i==obj.i;
//	}
	
}