package type_casting;

public class Rectangle_exmp {

	public static void main(String[] args) {
		Shape s1=new Circle("Red");			//upcasting
		Shape s2=new Rectangle("Blue");		//upcasting
		s1.draw();
		s2.draw();
		
		Circle c1=(Circle)s1;
		c1.calradius(6);
		Rectangle r1=(Rectangle)s2;
		r1.calarea(23, 50);
		System.out.println();
		//((Circle)s2).calradius(3.0);

	}
}
class Shape{
	public String color;
	
	public Shape(String color) 
	{
		this.color=color;
	}
	
	public void draw()
	{
		System.out.println("Drawing genetic Shape..!");
	}
}
class Circle extends Shape{
	
	public Circle(String color) {
		super(color);
	}
	
	public void draw()
	{
		System.out.println("Drawing circle of color "+color);
	}
	
	public void calradius(double r)
	{
		System.out.println("Circle radius is : "+r);
	}
	
}
class Rectangle extends Shape{
	
	public Rectangle(String color) 
	{
		super(color);
	}
	
	public void draw()
	{
		System.out.println("Drawing rectangle of color "+color);
	}
	public void calarea(double width,double height) {
		System.out.println("Rectangle area is : "+(width*height));
	}
	
	
}



















