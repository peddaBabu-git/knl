package comparable_and_comparator;

import java.util.Comparator;
import java.util.TreeSet;

public class Example_03 {

	public static void main(String[] args) {
		TreeSet<String> t1=new TreeSet<>(new Mycomparator());
		t1.add("run");
		t1.add("house");
		t1.add("jump");
		t1.add("respect");
		t1.add("orange");
		System.out.println(t1);

	}
}

class Mycomparator implements Comparator<String>{

	@Override
	public int compare(String o1, String o2) {
		// TODO Auto-generated method stub
		return o1.length() - o2.length();
	}
	
}