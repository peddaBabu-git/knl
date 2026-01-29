package patterns;

public class Pattern_prac {

	public static void main(String[] args) {
	
		int num=5;
		int space=0;
//		int di=1;
		
		for(int r=1; r<=num; r++)
		{
//			for(int a=1; a<=num; a++)
//			{
//				System.out.print(a+" " );
//				
//			}
			for(int b=1; b<=space; b++)
			{
			
				System.out.print("  ");
			}
			
			for(int a=1; a<=num; a++)
			{
				System.out.print(a+" " );
				
			}

			System.out.println();
			space=space+1;
			num--;
			
		}

	}

}
