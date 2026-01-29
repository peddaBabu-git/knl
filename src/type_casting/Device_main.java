package type_casting;

public class Device_main {

	public static void main(String[] args) {
		Device d1=new Smartphone("Realme",2);
		Device d2=new Laptop("Tink book",true);
			d1.poweron();
			d2.poweron();
			
			Smartphone s1=(Smartphone)d1;
			Laptop s2=(Laptop)d2;
			s2.openlid();
	}
}
class Device{
	public String brand;
	
	public Device(String brand)
	{
		this.brand=brand;
	}
	
	public void poweron()
	{
		System.out.println("Device + "+brand+" powering on");
	}
	
}
class Smartphone extends Device{
	
	public int simcount;
	
	public Smartphone(String brand,int simcount)
	{
		super(brand);
		this.simcount=simcount;
	}
	public void poweron()
	{
		System.out.println("Smartphone "+brand+" powering on with "+simcount+" SIM slots");
	}
	public void installapp(String appname)
	{
		System.out.println("Installing "+appname+" on smartphone "+brand);
	}
	
}
class Laptop extends Device{
	public boolean touchscreen;
	
	public Laptop(String brand,boolean touchscreen)
	{
		super(brand);
		this.touchscreen=touchscreen;
		
	}
	public void poweron()
	{
		System.out.println("Laptop "+brand+"powering on touchscreen "+touchscreen);
	}
	public void openlid()
	{
		System.out.println("Open lid of laptop "+brand);
	}
	
}
















