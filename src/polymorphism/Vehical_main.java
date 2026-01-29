package polymorphism;

public class Vehical_main {				//compile time polymer

	public static void main(String[] args) {
		ElectricVehicle e1=new ElectricVehicle("Tesla", 2026, 25000);
			
		System.out.println("fuel Capacity is : "+e1.calrange(13,3300));
		System.out.println("Battery Capacity : "+e1.calrange(3200.0));
		System.out.println("FUEL Capacity value : "+e1.calrange(34));
		
		e1.displayinfo();
	}
}

class Vehicle{
	public String brand;
	public int yearofmanu;
	
	public Vehicle(String brand,int yearofmanu)
	{
		this.brand=brand;
		this.yearofmanu=yearofmanu;
	}
	
	public void displayinfo()
	{
		System.out.println("Brand : "+brand);
		System.out.println("Year of manufacture : "+yearofmanu);
	}
	
	public double calrange(int fuelcapacity)
	{
		return 0;
		
	}
}

class ElectricVehicle extends Vehicle{
	public double battcapacity;

	public ElectricVehicle(String brand, int yearofmanu,double battcapacity) {
		super(brand, yearofmanu);
		this.battcapacity=battcapacity;
	}
	
	public double calrange(int fuelcapacity,double battcapacity)
	{
		return (fuelcapacity*battcapacity);
	}
	
	public double calrange(double battcapacity)
	{
		return battcapacity;
	}
	
	
	
}













