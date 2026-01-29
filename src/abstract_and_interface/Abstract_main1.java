package abstract_and_interface;

public class Abstract_main1{				//client class

	public static void main(String[] args) {
		Demo d=Helperclass.getobj();
		d.run();
//		d.fast();

	}
}

interface Demo{
	public void run();		//  (or)  void run();
	
//	public void fast();
}

class Lion implements Demo{
	
	public void run() {
		System.out.println("Run fast...!!");
	}
	
//	public void fast() {
//		System.out.println("fast fast...");
//	}
	
}

class Helperclass{
	public static Demo getobj()
	{
		Demo d=new Lion();			//this is upcasting...
		return d;
	}
}
