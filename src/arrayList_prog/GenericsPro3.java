package arrayList_prog;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class GenericsPro3 {

	public static void main(String[] args) {
		ArrayList<Integer> a1=new ArrayList<>(List.of(12,13,14,15));
		System.out.println(reverseArrayList(a1));
	}
	
	public static <T> ArrayList<T> reverseArrayList(ArrayList<T> list)
	{
		Collections.reverse(list);
		return list;
	}

}