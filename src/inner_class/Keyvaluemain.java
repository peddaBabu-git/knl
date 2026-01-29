package inner_class;

public class Keyvaluemain {

	public static void main(String[] args) {
		Keyvaluestore.Entry[] ob1= {
				new Keyvaluestore.Entry("Lasya", "vandha"),
				new Keyvaluestore.Entry("AP", "india"),
				new Keyvaluestore.Entry("mobile", "889716")
		};
		
		for(Keyvaluestore.Entry e: ob1) {
			System.out.println(e);
		}

	}
}

 class Keyvaluestore{
	
	 static class Entry{
		String key;
		String value;
		
		public Entry(String key, String value) {
			this.key=key;
			this.value=value;
		}
		public String toString() {
			return key+"="+value;
		}
	}
}