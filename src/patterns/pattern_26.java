package patterns;

public class pattern_26 {

	public static void main(String[] args) {
		
		int space=4;
		int star=1;
		for(int r=1;r<=5;r++)
		{
			for(int a=1;a<=space;a++)
			{
				System.out.print("  ");
			}
			for(int b=1;b<=star;b++)
			{
				System.out.print(" *  ");
			}
			System.out.println();
			System.out.println();
			space--;
			star++;
		}
		
	}
}

	