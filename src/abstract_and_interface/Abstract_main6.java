package abstract_and_interface;

public class Abstract_main6 {

	public static void main(String[] args) {
		SmartHomeDevice s1=DeviceManager.getDevice();
		s1.Acremote();
		s1.lightremote();
		s1.AcDown();
	}
}

interface Lightcontrol{
	
	public void lightremote();
}

interface Temperaturecontrol{
	
	public void Acremote();
	
	public void AcDown();
}

class SmartHomeDevice implements Lightcontrol,Temperaturecontrol{
	
	public void lightremote() {
		System.out.println("Light is controlled...!!");
	}
	
	public void Acremote() {
	System.out.println("Ac temperature is controlled...!!");	
	}
	
	public void AcDown() {
		System.out.println("Ac is downed...!!");
	}
	
}

class DeviceManager{			//helperclass
	
	public static SmartHomeDevice getDevice() {
		SmartHomeDevice s1=new SmartHomeDevice();
		return s1;
		
	}
	
}
