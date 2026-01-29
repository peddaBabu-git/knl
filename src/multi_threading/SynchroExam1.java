package multi_threading;

public class SynchroExam1 {		//synchronized & non synchronized

	public static void main(String[] args) 
	{
		WhatsApp ob=new WhatsApp();
		Raju t1=new Raju("raju", ob);
		Suresh t2=new Suresh("suresh", ob);
		t1.start();
		t2.start();
	}
}

class WhatsApp
{
	public synchronized void sendMessage(String name)
	{
		for(int i=1; i<=5; i++)
		{
			System.out.println(name+" Good Morning...!!");
			try
			{
				Thread.sleep(1000);
			}
			catch (InterruptedException e) 
			{
				e.printStackTrace();
			}
		}
	}
	
}

class Raju extends Thread
{
	String name;
	WhatsApp obj;
	public Raju(String name,WhatsApp obj)
	{
		this.name=name;
		this.obj=obj;
	}
	public void run()
	{
		obj.sendMessage(name);
	}
}

class Suresh extends Thread
{
	String name;
	WhatsApp obj;
	public Suresh(String name,WhatsApp obj)
	{
		this.name=name;
		this.obj=obj;
	}
	public void run()
	{
		obj.sendMessage(name);
	}
}



















