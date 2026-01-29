package abstract_and_interface;

public class Abstraact_Test4 {

	public static void main(String[] args) {
		

	}							
}

interface Datastorage{
	
	void connect();
	void save(String key, String value);
	String read(String key);						//this prog is pending...!!!
	void disconnect();
}

class FileStiorage implements Datastorage{
	private String filepath;
	
	public FileStiorage(String filepath) {
		this.filepath=filepath;
	}

	public void connect() {
		System.out.println("FileStiorage is connected..!!");
	}
	public void save(String key, String value) {
		System.out.println("FileStiorage key is "+key+" value : "+value);
	}
	public String read(String key) {
		return key;
	}
	public void disconnect() {
		System.out.println("FileStorage is disconnected..!!");
	}
	
}