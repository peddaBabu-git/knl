package treeSet;

import java.util.TreeSet;

public class Example02 {

	public static void main(String[] args) {
		TreeSet<Student> std=new TreeSet<Student>();
		std.add(new Student("B",12));
		std.add(new Student("D",10));
		std.add(new Student("A",10));
		std.add(new Student("C",10));
		System.out.println(std);
		
		
	}
}

class Student implements Comparable{
	String name;
	int age;
	
	public Student(String name,int age) {
		this.name=name;
		this.age=age;
	}
	public int compareTo(Object o) {
		Student a=(Student)o;
		return a.name.compareTo(this.name);
	}
	public String toString() {
		return "Name : "+name+", age : "+age;
	}
	
	
}