package types_of_inheritance;

public class Hierarc_inheri_2 {

	public static void main(String[] args) {
		Circle c1=new Circle(3.0);
		Rectangle01 r1=new Rectangle01(4.0,5.0);
		Triangle t1=new Triangle(6.0,4.0);
		c1.display();
		r1.display();
		t1.display();
		System.out.println(t1.area());
	}
}
class Shape01{
	
	public double area() {
		return 0;
	}
	public void display() {
		System.out.println("Generic shape...");
	}
}
class Circle extends Shape01{
	public double radius;
	
	public Circle(double radius) {
		this.radius=radius;
	}
	public double area() {
		return Math.PI*radius*radius;
	}
	public void display() {
		System.out.println("Circle with radius : "+radius);
	}
}
class Rectangle01 extends Shape01{
	public double length;
	public double width;
	
	public Rectangle01(double length,double width) {
		this.length=length;
		this.width=width;
	}
	public double area() {
		return length*width;
	}
	public void display() {
		System.out.println("Rectangle length = "+length+"  Width ="+width);
	}
}
class Triangle extends Shape01{
	public double base;
	public double height;
	
	public Triangle(double base,double height) {
		this.base=base;
		this.height=height;
	}
	public double area() {
		return 0.5*base*height;
	}
	public void display() {
		System.out.println("Triangle base = "+base+"  Height = "+height);
	}
}

















