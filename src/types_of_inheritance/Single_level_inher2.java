package types_of_inheritance;

public class Single_level_inher2 {

	public static void main(String[] args) {
		Rectangle r1=new Rectangle(5.0, 3.0);
		Shape s1=new Shape();
		s1.display();
		System.out.println(s1.area());
	
		r1.display();
		System.out.println("Area of rectangle is : "+r1.area());
		System.out.println("Perimeter is : "+r1.perimeter());
		System.out.println();
//		double k=r1.area();
//		System.out.println(k);
	}
}

class Shape{
	
	public double area() {
		return 0;
	}
	public void display() {
		System.out.println("This is a Shape...!");
	}
}
class Rectangle extends Shape{
	public double length;
	public double width;
	
	public Rectangle(double length,double width) {
		this.length=length;
		this.width=width;
	}
	public double area() {
		return length*width;
	}
	public void display() {
		System.out.println("Rectangle of length is : "+length+"and width is : "+width);
	}
	public double perimeter() {
		return 2*(length+width);
	}
	
}