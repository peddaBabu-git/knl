package patterns;

public class pattern_18 {		//own program

	public static void main(String[] args) {
		
		int space=4;
		int star=1;
		
		int ispace=1;
		int istar=7;
		
		for(int r=1;r<=9;r++)
		{
			
			if(r==6||r==7||r==8||r==9)
			{
				for(int c=1;c<=ispace;c++)
				{
					System.out.print("   ");
				}
				for(int d=1;d<=istar;d++)
				{
					System.out.print(" * ");
				}
				ispace++;
				istar=istar-2;
				System.out.println();
			}
			
	//=======================================		
			else{ 
				for(int a=1;a<=space;a++)
			{
				System.out.print("   ");
			}
			for(int b=1;b<=star;b++)
			{
				System.out.print(" * ");
			}
			space--;
			star=star+2;
			System.out.println();
			
			
				
		}
		
		}

	}

}



