package arrayList_prog;

import java.util.ArrayList;
import java.util.List;

public class Example05 {

	public static void main(String[] args) {
		
		ArrayList<String> a1=new ArrayList<>(List.of("a","b","c","d","e","f"));
		System.out.println("Original : "+a1);
		ArrayList<String> a2=new ArrayList<>();
		
		for(int i=2; i<=a1.size()-2; i++)
		{
			a2.add(a1.get(i));
		}
	System.out.println("Sub List : "+a2);
	}
}
