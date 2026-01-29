package multi_threading;

public class Example04 {

	public static void main(String[] args) {
//		try {
//			Thread.currentThread().join();  //it is infinity because main execute after main join
//		} 
//		catch (InterruptedException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//		
//		MyThread03 red=new MyThread03();
//		red.start();
//		MyThread04 black=new MyThread04(red);
//		black.start();

		for(int i=1; i<=5; i++)
		{
			try {
				Thread.sleep(1000);		//sleep method
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println("main thread..!!");
		}
		
	}
}

class MyThread03 extends Thread{
	public void run()
	{
		for(int i=1; i<=5; i++)
		{
			System.out.println("red thread..!!");
		}
	}
	
}

class MyThread04 extends Thread{
	Thread red;
	
	public MyThread04(Thread red)
	{
		this.red=red;
	}
	
	public void run()
	{
		try {
			red.join();
		} catch (InterruptedException e) 
		{	
			e.printStackTrace();
		}
		for(int i=1; i<=5; i++)
		{
			System.out.println("black thread..!!");
		}
	}
	
}