package abstract_and_interface;

public class interface_Test02 {

	public static void main(String[] args) {
		ElectricCar e1=new ElectricCar("Lambarginy");
		e1.startEngine();
		e1.playMusic("manasuni kastha paduneditheee...!!");
		e1.stopMusic();
		e1.charge(-20);
		e1.offEngine();
		
		e1.playMusic("shanta bhai....!!");
		e1.stopMusic();
		
	}
}

interface Chargeable{
	public void charge(double amount);
	
	
}

interface Playable{
	
	public void playMusic(String songName);
	
	public void stopMusic();
	
}

class ElectricCar implements Chargeable, Playable{
	String model;
	double batterylevel;
	boolean engineon;
	
	public ElectricCar(String model) {
		this.model=model;
		this.batterylevel=100;
		this.engineon=false;
	}
	
	public void charge(double amount) {
		batterylevel=batterylevel+amount;
		if(batterylevel<=100)
		{
			System.out.println("ElectricCar "+model+" charged to "+batterylevel+"%");
		}
		else {
			System.out.println("Invalid charging...!!...please check...!!");
		}
	}
	
	public void playMusic(String songName) {
		if(engineon==true)
		{
			System.out.println("ElectricCar "+model+" playing song "+songName);
		}
		else {
			System.out.println("ElectricCar "+model+" cannot play music...!! engine is off...!!");
		}
	}
	
	public void stopMusic() {
		if(engineon==true)
		{
			System.out.println("ElectricCar "+model+" stopped music");
		}
		else {
			System.out.println("ElectricCar "+model+" cannot stop music engine is off");
		}
	}
	
	public void startEngine() {
		engineon=true;
		System.out.println("ElectricCar "+model+" engine started...!!");
	}
	public void offEngine() {
		engineon=false;
		System.out.println("ElectricCar "+model+" engine is turnoff...!!");
	}
	
	
}














