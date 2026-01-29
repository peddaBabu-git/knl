package patterns;

public class pattern_05 {

	public static void main(String[] args) {
		
		for(int i=1;i<=5;i++)
		{
			for(int p=1;p<=5;p++)
			{
				if(i==3 && p==2)
				{
					System.out.print(" $ ");
				}
				else if(i==4 && p==5)
				{
					System.out.print(" @ ");
				}
				else
				{
					System.out.print(" * ");
				}
			}
			System.out.println();
			
		}
		
		
	}

}
