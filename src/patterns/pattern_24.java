package patterns;

public class pattern_24 {

	public static void main(String[] args) {
		
		int star=5;
		for(int r=1;r<=5;r++)
		{
			for(int a=1;a<=star;a++)
			{
				System.out.print(" * ");
			}
			System.out.println();
			System.out.println();
			star--;
		}

	}

}
