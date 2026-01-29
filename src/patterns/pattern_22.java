package patterns;

public class pattern_22 {

	public static void main(String[] args) {
		
		int star=1;
		
		for(int r=1;r<=5;r++)
		{
			for(int c=1;c<=star;c++)
			{
				System.out.print(" * ");
			}
			System.out.println();
			System.out.println();
			star++;
		}

	}

}
