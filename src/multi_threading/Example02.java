package multi_threading;

public class Example02 {

	public static void main(String[] args) {
		MyThread2 red=new MyThread2();
		red.start();
		MyThread3 black=new MyThread3();
		red.start();

	}
}

class MyThread2 extends Thread{
	public void run() {
		for(int i=1; i<=5; i++)
		{
			System.out.println("red thread");
		}
	}
}

class MyThread3 extends Thread{
	
	public void run() {
		try {
		Thread.yield();
		}catch(Exception e) {
			e.printStackTrace();
		}
		for(int i=1; i<=5; i++)
		{  
			System.out.println("black thread");
		}
	}
}