package inner_class;

public class Mathmain {

	public static void main(String[] args) {
		Mathutil.Circle c1=new Mathutil.Circle(2.5);
		Mathutil.Circle c2=new Mathutil.Circle(5.0);
		System.out.println("Area of radius is : "+c1.area());
		System.out.println("Circumference is : "+c1.circumference());
		System.out.println("Secoun area of radius is : "+c2.area());
	}
}

class Mathutil{
	
	private static double pi=3.141;
	
	static class Circle{
		private double radius;
		
		public Circle(double radius) {
			this.radius=radius;
		}
		public double area() {
			return pi*radius*radius;
		}
		public double circumference() {
			return 2*pi*radius;
		}
	}
}