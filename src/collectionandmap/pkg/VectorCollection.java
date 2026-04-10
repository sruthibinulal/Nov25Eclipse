package collectionandmap.pkg;

import java.util.Iterator;
import java.util.Vector;

public class VectorCollection {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Vector li = new Vector();
		
		li.add(1);
		li.add("Hi");
		li.add("Nice to meet you");
		
		System.out.println("Elements  : "+li);
		
		li.add(58);
		
		for(int i = 1; i<li.size();i++) {
			System.out.println(li.get(i));
			
			//second way
			Iterator itr = li.iterator();
			while ( itr.hasNext()) {
				System.out.println(itr.next());
		}

	}

}
}
