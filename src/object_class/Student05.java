package object_class;

public class Student05 {		//finalize method

	public static void main(String[] args) {
		Test1 t1=new Test1(10);
		Test1 t2=new Test1(20);
		
		t1=null;
		t2=null;
		
		System.gc();
		System.out.println("End of main");
		
	}
}

class Test1{
	
	private int resid;
	
	public Test1(int resid) {
		this.resid=resid;
	}
	
	public void cleanup() {
		System.out.println("cleaning up resource "+resid);
	}
	
	public void finalize() {
		System.out.println("Finalize resource "+resid);
		cleanup();
	}
}