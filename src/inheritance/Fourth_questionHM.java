package inheritance;

public class Fourth_questionHM {

	public static void main(String[] args) {
		Dog d1=new Dog("Dog",10,25,"Boxer","tikka is trained");
		d1.eat();
		d1.sleep();
		d1.makesound();
		d1.fetch();
		
		Cat c1=new Cat("Cat",5,3,"white","house_Cat");
		System.out.println("==============================");
		c1.eat();
		c1.sleep();
		c1.meow();
	}
}

class Animal{
	public String name;
	public int age;
	public int weight;
	
	public Animal(String name,int age,int weight) {
		this.name=name;
		this.age=age;
		this.weight=weight;
	}
	public void eat() {
		System.out.println(name+" is eating veg and non-veg");
	}
	public void sleep() {
		System.out.println(name+" is sleeping ");
	}
	public void makesound() {
		System.out.println(name+" is make a sound");
	}
}

class Dog extends Animal{
	public String breed;
	public String trained;
	
	public Dog(String name,int age,int weight,String breed,String trained) {
		super(name,age,weight);
		this.breed=breed;
		this.trained=trained;
	}
	public void bark() {
		System.out.println("it is bark dog...!!");
	}
	public void fetch() {
		System.out.println("it is fetch dog..!");
	}
}

class Cat extends Animal{
	public String color;
	public String isindoor;
	
	public Cat(String name,int age,int weight,String color,String isindoor) {
		super(name,age,weight);
		this.color=color;
		this.isindoor=isindoor;
	}
	public void meow() {
		System.out.println(name+" is make a sound..!");
		System.out.println("meow meow meow meow meow......!!!");
	}
	public void scratch() {
		System.out.println("cat is scratch the house...!!");
	}
}