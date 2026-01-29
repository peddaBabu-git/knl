package patterns;

public class patterns_27 {

	public static void main(String[] args) {

		int space=5;
		int pair=1;
		for(int r=0;r<=5;r++)
		{
			for(int a=1;a<=space;a++)
			{
				System.out.print("  ");	
			}
			
			int x=1;
			int num=r;
			int den=1;
			
			for(int b=1;b<=pair;b++)
			{
			System.out.print(" "+x+"  ");
			
			x=(x*num)/den;
			num--;
			den++;
			
		
			}
			
		System.out.println();
		System.out.println();
		space--;
		pair++;
		}

	}

}
