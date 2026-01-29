package patterns;

public class pattern_17 {

	public static void main(String[] args) {
		
		int space=0;
		int star=9;
		
		for(int r=1;r<=5;r++)
		{
			for(int a=1;a<=space;a++)
			{
				System.out.print("   ");
			}
			for(int b=1;b<=star;b++)
			{
				System.out.print(" * ");
			}
			space++;
			star=star-2;
			System.out.println();
		}
		
	
	}

}

//* * * * * * * * *     
//  * * * * * * *
//    * * * * *
//      * * * 
//        * 
