package methodsandconstructor;

import java.util.Scanner;
public class FnWthRtTypAndParam {
	
 public static String evenOdd(int num) {
	return (num%2==0) ? "Even" : "Odd";
}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner scan = new Scanner ( System.in);
		System.out.println("Enter a Number : ");
		int num = scan.nextInt();
		System.out.println(evenOdd (num));
	}

}
