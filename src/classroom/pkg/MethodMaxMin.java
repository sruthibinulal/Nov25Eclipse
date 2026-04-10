package classroom.pkg;

import java.util.Scanner;

public class MethodMaxMin {
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter 1st Number : ");
		int a = scan.nextInt();
		
		System.out.println("Enter 2nd Number : ");
		int b = scan.nextInt();
		
		System.out.println("Enter 3rd Number : ");
		int c = scan.nextInt();
		
		System.out.println("Minimum Number is : "+Math.min(a,b));
		System.out.println("Maximum Number is : "+Math.max(b, c));
	}

}
