package arrayList_prog;

public class GenericsPro2 {

	public static void main(String[] args) {
		Integer [] a= {10,20,30,40,50};
		String [] b= {"east","west","north","south"};
		Boolean [] c= {true,false,true};
		run(a);
		run(b);
		run(c);
	}
		public static <T> void run(T[] z)
		{
			for(T i:z)
			{
				System.out.println(i+" ");
			}
			System.out.println();
		}
	
}
