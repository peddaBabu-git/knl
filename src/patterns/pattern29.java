package patterns;

public class pattern29 {

	public static void main(String[] args) {
//		int star=6;
//		
//		
//		for(int r=1;r<=6;r++)
//		{
//			int x=r;
//			int y=6;
//			for(int c=1;c<=star;c++)
//			{
//				System.out.print(" "+x+" ");
//				x=x+y;
//				y--;
//			}
//			System.out.println();
//			star--;
//		}
//		
		//		 or
		
//		int space=6;
//		for(int r=1;r<=6;r++)
//		{
//			int x=r;
//			
//			int y=6;
//			for(int c=1;c<=space;c++)
//			{
//				System.out.print(" "+x+" ");
//				x=x+y;
//				y--;
//			}
//			System.out.println();
//			space--;
//		}
		
		// 			0r
		
		for(int r=1;r<=6;r++)
		{
			int x=r;
			for(int c=6;c>=1;c--)
			{
				if(r<=c)
				{
				System.out.print(" "+x+" ");
				x=x+c;
				}
			}
			System.out.println();
		}

	}

}
