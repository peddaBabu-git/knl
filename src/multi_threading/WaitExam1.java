package multi_threading;

public class WaitExam1 {

	public static void main(String[] args) throws InterruptedException {
		Rajabhai r=new Rajabhai();
		r.start();
		System.out.println("Main thread..!!");
		System.out.println("Main thread enters wait state...");
		synchronized(r)
		{
			r.wait();
		}
		System.out.println("main got notified by ravi...!!");
		System.out.println("main continoued execution..");
		System.out.println("main terminates...!!");
	}
}

class Rajabhai extends Thread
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