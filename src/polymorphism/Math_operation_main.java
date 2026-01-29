package polymorphism;

public class Math_operation_main {					////compile time polymer

	public static void main(String[] args) {
		AdvanceMathoperations a1=new AdvanceMathoperations("Covid_19", 12);
		System.out.println("INT INT method : "+a1.compute(10, 20));
		System.out.println("double double method : "+a1.compute(10.0, 20.0));
		
		System.out.println("String String method : "+a1.compute("RAJU ","REKHA"));
		System.out.println("double int method : "+a1.compute(10.0, 2));
		System.out.println("int double method : "+a1.compute(10, 2.0));
		
		Mathoperation m1=new Mathoperation("Sindoor");
		System.out.println(m1.compute("Raju_bhai ", " Free_fire"));
		
	}
}
class Mathoperation{
	public String operationname;
	
	public Mathoperation(String operationname)
	{
		this.operationname=operationname;
	}
	
	public int compute(int a,int b)		//method overloading
	{
		return a+b;
	}
	
	public double compute(double a,double b)	//mol
	{
		return a*b;
	}
	
	public String compute(String a,String b)		//mol
	{
		return a+""+b;
	}
	
}

class AdvanceMathoperations extends Mathoperation{
	
	public int precision;
	public AdvanceMathoperations(String operationname,int precision)
	{
		super(operationname);
		this.precision=precision;
	}
	
	public double compute(int a, double b)
	{
		return a*b*a*b;
	}
	public double compute(double a, int b)
	{
		return a+b+a+b;
	}
	
	
}


















