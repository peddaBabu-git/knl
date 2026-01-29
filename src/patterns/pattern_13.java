package patterns;

public class pattern_13 {

	public static void main(String[] args) {
		
		for(int i=1;i<=5;i++)
		{
			for(int r=1;r<=5;r++)
			{
				if(i+r==6)
				{
					System.out.print(" * ");
				}
				else
				{
					System.out.print("  ");
				}
			}
			System.out.println();
		}

	}

}
