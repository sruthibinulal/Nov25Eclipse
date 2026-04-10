package collectionandmap.pkg;

import java.util.PriorityQueue;

public class PriorityDequeueCollectn {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		PriorityQueue<String> ob = new PriorityQueue<String>();
		
		ob.add("Hi");
		ob.add("Hello");
		ob.add("How");
		ob.add("Are");
		ob.add("You");
		ob.add("100");
		
		System.out.println("Elements : "+ob);
		ob.add("58");
		
		ob.remove();
		System.out.println(ob);
		
		
		}

	}


