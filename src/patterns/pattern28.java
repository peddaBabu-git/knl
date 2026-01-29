package patterns;

public class pattern28 {

	public static void main(String[] args) {
		
		int star=1;
		int space=8;
		for(int r=1;r<=9;r++)
		{
			for(int a=1;a<=star;a++)
			{
				System.out.print(" * ");
			}
			for(int b=1;b<=space;b++)
			{
				System.out.print("   ");
			}
			for(int c=1;c<=star;c++)
			{
				System.out.print(" * ");
			}
			System.out.println();
			System.out.println();
			
			if(r<=4)
			{	
			star++;
			space=space-2;
			}
			else
			{
				star--;
				space=space+2;
			}
		}

	}

}
