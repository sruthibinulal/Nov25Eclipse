package collectionandmap.pkg;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.Iterator;

public class LinkedListCollection {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LinkedList<Integer> li = new LinkedList<Integer>();
		
		// to add elements
		li.add(12);
		li.add(52);
		li.add(35);
		li.add(68);
		
		System.out.println("Elements are : "+li);
		
		li.add(99);  //dupli
		System.out.println("New array : "+li);
		
		//print sequentially
		for(int data : li) {
			System.out.println(data);
		}
		
		//second way
			Iterator itr = li.iterator();
				
				while ( itr.hasNext()) {
					System.out.println(itr.next());
	}

}
}
