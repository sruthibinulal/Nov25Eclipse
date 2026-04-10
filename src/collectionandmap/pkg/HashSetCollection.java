package collectionandmap.pkg;

import java.util.HashSet;
import java.util.Iterator;

public class HashSetCollection {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		HashSet<String> ob = new HashSet<String>();
		
		ob.add("Sruthi");
		ob.add("Amjith");
		ob.add("Divya");
		ob.add("Libina");
		
		System.out.println(ob);
		ob.add("Hridya");
		System.out.println(ob);
		
		for(String data : ob) {
			System.out.println(data);
		}
		System.out.println();
		Iterator itr = ob.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
					}
		ob.add(null);
		
		ob.add("Amjith");
		ob.add("Shakeeb");
		System.out.println(ob);

	}

}
