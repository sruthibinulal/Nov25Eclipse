package collectionandmap.pkg;

import java.util.ArrayDeque;

public class ArrayDeQueueCollectn {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayDeque ob = new ArrayDeque ();
		
		ob.add(100);
		ob.add("Hi");
		ob.add("helo");
		ob.add("welcome");
		
		System.out.println("Elemnts : "+ob);
		
		ob.add(100);
		System.out.println(ob);
		
		System.out.println("Top ele : "+ob.peek());
		
		System.out.println("1st : "+ob.peekFirst());
		System.out.println("last : "+ob.peekLast());
		
		System.out.println("del : " +ob.poll());
		System.out.println("1st : "+ob.pollFirst());
		System.out.println("last : "+ob.pollLast());

		System.out.println(ob);
		

	}

}
