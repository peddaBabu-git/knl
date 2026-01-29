package multi_threading;

public class SynchroExam2 {

	public static void main(String[] args) {
		Interview ob=new Interview();
		Raju1 t1=new Raju1("raju", ob);
		Suresh1 t2=new Suresh1("Suresh", ob);
		t1.start();
		t2.start();
		
	}
}

class Interview {
	public void attendInterview(String name)
	{
		System.out.println(name+" : get ready...!");
		System.out.println(name+" had breakfast...!");
		System.out.println(name+" took a bus company...!!");
		System.out.println(name+" waiting in the for interview");
		synchronized(this)
		{
			System.out.println(name+" going tointerview room..!");
			System.out.println(name+" answer the question..!!");
			System.out.println(name+" comeing out of room...!!");
		}
		System.out.println(name+" return to pg...!!");
		
	}
	
}

class Raju1 extends Thread
{
	String name;
	Interview obj;
	public Raju1(String name, Interview obj)
	{
		this.name=name;
		this.obj=obj;
	}
	public void run()
	{
		obj.attendInterview("raju");
	}

}

class Suresh1 extends Thread
{
	String name;
	Interview obj;
	public Suresh1(String name, Interview obj)
	{
		this.name=name;
		this.obj=obj;
	}
	public void run()
	{
		obj.attendInterview("Suresh");
	}
}