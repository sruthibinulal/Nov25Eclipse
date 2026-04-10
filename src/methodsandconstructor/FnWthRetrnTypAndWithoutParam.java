package methodsandconstructor;

import java.util.Scanner;

public class FnWthRetrnTypAndWithoutParam {
	
	public int addition() {
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Enter 1st value ; ");
		int a = scan.nextInt();
		
		System.out.println("Enter 2nd value ; ");
		int b = scan.nextInt();
		
		System.out.println("Enter 3rd value ; ");
		int c = scan.nextInt();
		
		return a+b+c;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		FnWthRetrnTypAndWithoutParam ob = new FnWthRetrnTypAndWithoutParam();
		
		//System.out.println(ob.addition());
		
		int add =ob.addition();
		System.out.println(add);
	}

}
