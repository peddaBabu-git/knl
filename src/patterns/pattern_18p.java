package patterns;

public class pattern_18p {

	public static void main(String[] args) {
		
		int star=1;
		for(int r=1;r<=9;r++)
		{
			for(int a=1;a<=star;a++)
			{
				System.out.print(" * ");
				
			}
			System.out.println();
			
			if(r<=4)
			{
				star++;
			}
			else {
				star--;
			}
		}

	}

}
