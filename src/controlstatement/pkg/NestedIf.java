package controlstatement.pkg;

public class NestedIf {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// Syntax 1----------------------------------------------
		
       int num = 50;
		
		if (num%2 == 0){
			
			  if (num>0) {
			   System.out.println(num+ " is even number ");
			
		}
		
		}
		
		
		//Syntax 2--------------------------------------------------
         int num1 = 55;
		
		if (num1%2 == 0){
			
			if (num1>0) {
			System.out.println(num1+ " is even number ");
			
		}
		}
		
		else {
		
			
			System.out.println(num1+ " is odd");

	}

		//Syntax 3-------------------------------------------------
		
		int num2 = 65;
		 if (num2%2 == 0) {
			 if (num2>0) {
				 System.out.println(num2 + " is even");}
			 else {
				 System.out.println(num2+ " is positive");
			 }
		 }
	
		else {
		     System.out.println(num2 + " is odd");		 
			 }
		 }
		 }


