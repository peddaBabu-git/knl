package multi_threading;

public class WaitExam2 {

	public static void main(String[] args) throws InterruptedException {
		Raja_bhai r=new Raja_bhai();
		r.start();
		System.out.println("Main thread added water..!!");
		System.out.println("Main thread added tea powder...!");
		System.out.println("main thread added suger...!");
		System.out.println("main goes to sleep...!!");
		Thread.sleep(2000);
		System.out.println("main thread wokeup from sleep and started waiting"+"from milk boy to deliver milk...!!");
		synchronized(r)
		{
			r.wait();
		}
		System.out.println("main got milk...!!");
		System.out.println("main continoued preparation..");
		System.out.println("main terminates...!!");
	}
}

class Raja_bhai extends Thread
{
	public void run()
	{
		System.out.println("Raju bhai is running...!!");
		System.out.println("RAju bhai notify main thread..!!");
		synchronized(this)
		{
			notify();
		}
	}
	
}