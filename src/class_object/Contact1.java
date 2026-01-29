package class_object;

public class Contact1 {
	public String name;
	public String contactnum;
	public static String nationality="INDIA";
	public String bloodgrup;
	{
		System.out.println("name : "+name);
	}
	

	public static void main(String[] args) {
		
		Contact1 c1=new Contact1();
		Contact1 c2=new Contact1();
		Contact1 c3=new Contact1();
		Contact1 c4=new Contact1();
		
		c1.name="Raju";
		c1.contactnum="93908911";
		c1.bloodgrup="o+ve";
		
		c2.name="rek";
		c2.contactnum="93908945";
		c2.bloodgrup="AB+ve";
		
		c3.name="chan";
		c3.contactnum="8897161";
		c3.bloodgrup="0-ve";
		
		c4.name="vais";
		c4.contactnum="2345678";
		c4.bloodgrup="Ab-ve";
		
		System.out.println(c1.name);
		System.out.println(c1.contactnum);
		System.out.println(c1.nationality);
		System.out.println(c1.bloodgrup);
		System.out.println();
		System.out.println(c2.name);
		System.out.println(c2.contactnum);
		System.out.println(c2.nationality);
		System.out.println(c2.bloodgrup);
		System.out.println();
		System.out.println(c3.name);
		System.out.println(c3.contactnum);
		System.out.println(c3.nationality);
		System.out.println(c3.bloodgrup);
		System.out.println();
		System.out.println(c4.name);
		System.out.println(c4.contactnum);
		System.out.println(c4.nationality);
		System.out.println(c4.bloodgrup);
		
		
		
	}


}
//same as Contact_mainclass also...