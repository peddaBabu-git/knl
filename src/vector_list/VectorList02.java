package vector_list;

import java.util.List;
import java.util.Vector;

public class VectorList02 {		//own question

	public static void main(String[] args) {
		Vector<Integer> v1=new Vector<Integer>(List.of(10,20,30,40,50));
		Vector<Integer> v2=new Vector<Integer>(List.of(20,60,40,30,90));
		Vector<Integer> v3=new Vector<Integer>();
		
		for(int i=0; i<=v1.size()-1; i++)
		{
			if(v3.contains(v1.get(i))==false)
			{
				v3.add(v1.get(i));
			}
		}
		for(int i=0; i<=v2.size()-1; i++)
		{
			if(v3.contains(v2.get(i))==false)
			{
				v3.add(v2.get(i));
			}
		}
		System.out.println(v3);
	}

}
