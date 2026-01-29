package abstract_and_interface;

public class Interface_Test01 {

	public static void main(String[] args) {
		Robot r1=new Robot("12345");
		r1.moveto(300, 350);
		r1.store();
		//r1.moveto(3000, 3500);
		r1.retrieve();
		//r1.store();
		//   r1.moveto(30000, 35000);

	}
}

interface Movable{
	
	public void moveto(double newX, double newY);
	
}

interface Storable{
	public void store();
	
	public void retrieve();
	
}

class Robot implements Movable, Storable{
	String id;
	double xPosition;
	double yPosition;
	boolean stored;
	
	public Robot(String id) {		//	<== constructor
		this.id=id;
		this.xPosition=0;
		this.yPosition=0;
		this.stored=false;
	}
	
	public void moveto(double newX, double newY) {
		if(stored==false) 
		{
			xPosition=newX;
			yPosition=newY;
			System.out.println("Robot "+id+" moved to newX and newY..."+newX+"  "+newY);
		}
		else
		{
			System.out.println("Robot "+id+" cannot move..!! it is stored..!!");
		}
	}
	
	public void store() {
		stored=true;
		System.out.println("Robot "+id+" stored at position "+xPosition+"  "+yPosition);
	}
	
	public void retrieve() {
		if(stored==true)
		{
			stored=false;
			System.out.println("Robot "+id+" retrieved from storage at "+xPosition+"  "+yPosition);
		}
		else
		{
			System.out.println("Robot "+id+" is not stored...!!");
		}
	}
	
	
}


















