package non_static_methods;

public class Example5 {
		public static int x=22;
		public static int y=33;
	public static void main(String[] args) {
		
		System.out.println(x);
		System.out.println(y);
		jump();
		meth();
	}
	public static void jump() {
		x=55;
		y=66;
	}
	public static void meth() {
		System.out.println(x);
		System.out.println(y);
	}

}
