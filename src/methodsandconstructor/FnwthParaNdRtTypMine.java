package methodsandconstructor;

import java.util.Scanner;

public class FnwthParaNdRtTypMine {

	public int addition(int a, int b) {
		return a+b;
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub 
		
		FnwthParaNdRtTypMine ob = new FnwthParaNdRtTypMine();
		 Scanner scan = new Scanner(System.in);
		 
		 System.out.println("Enter 1st Number : ");
		 int a = scan.nextInt();
		 
		 System.out.println("Enter 2nd Number : ");
		 int b = scan.nextInt();
		 
		 int add = ob.addition(a, b);
		 System.out.println(add);

	}

}
