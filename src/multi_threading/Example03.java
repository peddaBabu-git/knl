package multi_threading;

public class Example03 {

	public static void main(String[] args) {
		MyThread01 red=new MyThread01();
		red.start();
		
		try 
		{
			red.join();
		}
		catch (InterruptedException e) 
		{	
			e.printStackTrace();
		}
		
		for(int i=1; i<=5; i++)
		{
			System.out.println("main thread..!");
		}

	}
}

class MyThread01 extends Thread{
	
	public void run()
	{
		for(int i=1; i<=5; i++)
		{
			System.out.println("red thread..");
		}
	}
}