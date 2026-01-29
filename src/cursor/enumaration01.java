package cursor;

import java.util.Enumeration;
import java.util.List;
import java.util.Vector;

public class enumaration01 {

	public static void main(String[] args) {
		Vector<Integer> v=new Vector<Integer>(List.of(12,34,56,78,91));
		int sum=0;
		Enumeration e=v.elements();
		while(e.hasMoreElements())
		{
			sum=sum+(int)e.nextElement();
		}
		System.out.println("sum of elements : "+sum);
		System.out.println("Average is : "+sum/v.size());

	}

}
