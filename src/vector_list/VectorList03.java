package vector_list;

import java.util.List;
import java.util.Vector;

public class VectorList03 {

	public static void main(String[] args) {
		Vector<String> v1=new Vector<String>(List.of("raju","bhai","king","lion"));
		Vector<String> v2=new Vector<String>(List.of("raju","babu","tiger","king"));
		Vector<String> in=new Vector<String>();
		
		for(int i=0; i<=v1.size()-1; i++)
		{
			if(v2.contains(v1.get(i)))
			{
				in.add(v1.get(i));
			}
		}
		System.out.println(in);
	}

}
