package novemberst.pkg;

import java.util.Scanner;

public class ScannerDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String name;
		int age;
		long phno;
		float totalmarks;
		byte fees;
		short amount;
		boolean joinornot;
	
	Scanner scan =	new Scanner(System.in);
	
	System.out.println("Student Details");	
	System.out.println("======================");
	System.out.println("Enter your Name :");
	
		name= scan.nextLine();
		
	
	System.out.println("Enter your Age :");
	 
		age = scan.nextInt();
	
		System.out.println("Enter your Ph No :");	
		
		phno = scan.nextLong();
		
		System.out.println("Enter your Total Marks :");	
		
		totalmarks = scan.nextFloat();
		
		System.out.println("Enter your fees :");
		
		fees = scan.nextByte();
		
		System.out.println("Join or Not :");
		
		joinornot = scan.nextBoolean();
		
		System.out.println("Enter your Amount :");
		
		amount = scan.nextShort();
		
	System.out.println("Name ="+name+"\nAge ="+age+"\nPhone Number="+phno+"\nTotal Marks ="+totalmarks+"\nFees ="+fees+"\nAmount="+amount+"\nJoin or Not ="+joinornot);	
	//	System.out.println(amount);
	}

}
