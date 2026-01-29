package arrayList_prog;

public class GenericsPro1 {

	public static void main(String[] args) {
		identify("RAju");
		identify(123);
		identify(10.9);

	}
	public static <T> void identify(T k)
	{
		System.out.println(k);
	}

}
