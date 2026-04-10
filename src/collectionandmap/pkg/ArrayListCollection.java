package collectionandmap.pkg;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;



public class ArrayListCollection {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List li = new ArrayList();
		li.add("Sruthi");
		li.add(25);
		li.add("Divya");        // to add elements
		li.add(26);
		li.add("Libina");
		li.add(27);
		li.add("Hridya");
		li.add(28);
		System.out.println(li);
		
		// add new value(duplicate)		
		li.add(30);
		System.out.println(li);
		
		// ramdom get
		System.out.println("5th element : "+li.get(5));
		
		//size of collection
		System.out.println("Size of collection : "+li.size());
		
		//change value
		li.set(5,26);
		System.out.println(li);
		
	//sequential list- 1st
		for(int i = 1;i<li.size();i++) {
			System.out.println(li.get(i));
		}
		
		//second way
		Iterator itr = li.iterator();
		while ( itr.hasNext()) {
			System.out.println(itr.next());
			
		}
		
		//new collection 
		List li1 = new ArrayList();
		
		//copy all collection into another collection 
		li1.addAll(li);
		System.out.println(li1);
		
		//remove particular element
		li1.remove(6);
		System.out.println(li1);
		
		//remove all elements
		li1.removeAll(li1);
		System.out.println(li1);
		

	}

}
