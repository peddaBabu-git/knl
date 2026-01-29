package types_of_inheritance;

public class Hierarc_inheri_1 {

	public static void main(String[] args) {
		Dog d=new Dog("Buddy");
		d.eat();
		d.bark();
		System.out.println();
		Cat c=new Cat("jubby");
		c.eat();
		c.meow(); 
	}
}
class Animal{
	public String name;
	
	public Animal(String name) {
		this.name=name;
	}
	public void eat() {
		System.out.println(name+" is eating...");
	}
}
class Dog extends Animal{
	
	public Dog(String name) {
		super(name);
	}
	public void bark() {
		System.out.println(name+" is barking...");
	}
}
class Cat extends Animal{
	public Cat(String name) {
		super(name);
	}
	public void meow() {
		System.out.println(name+" is meowing...");
	}
}