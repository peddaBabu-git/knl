package polymorphism;

public class Run_time_polymer {

	public static void main(String[] args) {
		Animal a1=new Dog("liyon",15,"dog_bread");		//upcasting
		Animal a2=new Cat("Whity",5,"white_cat");		//upcasting
		
		a1.makesound();
		a1.eat();
		//a1.fetch();
		Dog d1=(Dog)a1;			//down casting 
		d1.fetch();
		System.out.println();
		
		a2.makesound();
		a2.eat();
		//a2.scratch();
		Cat c1=(Cat)a2;
		c1.scratch();
	}
}

class Animal{
	public String name;
	public int age;
	
	public Animal(String name,int age)
	{
		this.name=name;
		this.age=age;
	}
	public void makesound()
	{
		System.out.println("Animal is make a sound...!");
	}
	public void eat()
	{
		System.out.println("Animal is eating...!");
	}

}

class Dog extends Animal{
	public String breed;
	
	public Dog(String name,int age,String breed) {
		super(name,age);
		this.breed=breed;
	}
	
	public void makesound()
	{
		System.out.println("Dog barks...!");
	}
	public void  eat()
	{
		System.out.println("Dog is eating...!");
	}
	
	public void fetch()
	{
		System.out.println("Dog is fetching the ball...!");
	}
	
}

class Cat extends Animal{
	public String color;
	
	public Cat(String name,int age,String color)
	{
		super(name,age);
		this.color=color;
	}
	
	public void makesound() {
		System.out.println("Cat meows...!!");
	}
	public void eat() {
		System.out.println("cat eats cat food..!");
	}
	public void scratch() {
		System.out.println("Cat is scratching...!!");
	}
}

















