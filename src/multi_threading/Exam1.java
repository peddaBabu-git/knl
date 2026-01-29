package multi_threading;

public class Exam1 {

	public static void main(String[] args) {
		System.out.println(Thread.currentThread().getName());
		MyThread t = new MyThread();
		System.out.println(t.getName());
		
		t.setName("Raja");
		System.out.println(t.getName());
		Thread.currentThread().setName("raja bhai");
		System.out.println(Thread.currentThread().getName());
		
	}
}

class MyThread extends Thread{
	
}