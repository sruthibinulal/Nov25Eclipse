package collectionandmap.pkg;

import java.util.Stack;

public class StackCollection {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Stack ob = new Stack();
		
		ob.push(25);
		ob.push("hi");			//to add push in stack
		ob.push(58);
		ob.push(89);
		System.out.println(ob);
		
		
		
		System.out.println("Last element : "+ob.peek());   //last element view
		 
			
		ob.pop();
		System.out.println(ob.peek()); 	//DELETE 
	}

}
