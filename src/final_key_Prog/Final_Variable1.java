package final_key_Prog;

public class Final_Variable1 {
	public final static int x=200;
	
	public final int y;
	
	public Final_Variable1() {
		y=300;
	}
	
	public static void main(String[] args) {
		System.out.println(x);
		//System.out.println(y);     //error
	}

}
