package patterns;

public class pattern_20 {

	public static void main(String[] args) {
		
		int space=4;
		int star=1;
		
		for(int r=1;r<=9;r++)
		{
			for(int a=1;a<=space;a++)
			{
				System.out.print("   ");
			}
			for(int b=1;b<=star;b++)
			{
				System.out.print(" * ");
			}
			System.out.println();
			
			if(r<=4)
			{
				space--;
				star=star+2;
			}
			else
			{
				space++;
				star=star-2;
			}
		}

	}

}
