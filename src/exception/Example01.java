package exception;

public class Example01 {
	
	public static void run() {
		System.out.println("Kushi typing...!!");
		kushi();
	}
	
	public static void kushi() {
		System.out.println("Im kushi here...!!");
		//raju();
		System.out.println(10/0);
		raju();
	}
	public static void raju() {
		System.out.println("Im raju here...!!");
		
	}

	public static void main(String[] args) {
		Example01.run();

	}
}
