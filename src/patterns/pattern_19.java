package patterns;

public class pattern_19 {

	public static void main(String[] args) {
		
		int space=4;
		int star=1;
		for(int r=1;r<=9;r++ )
		{
			for(int b=1;b<=space;b++)
			{
				System.out.print("   ");
			}
			for(int a=1;a<=star;a++)
			{
				System.out.print(" * ");
			}
			System.out.println();
			
			if(r<=4)
			{
				space--;
				star++;
			}
			else {
				space++;
				star--;
			}
		}

	}

}
