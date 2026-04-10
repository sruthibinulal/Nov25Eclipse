package classroom.pkg;
import java.util.Scanner;

public class ClassWork26SmallestValue {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter value a:");		
		int a = scan.nextInt();
		
		System.out.println("Enter value b:");
		int b = scan.nextInt();
		
		System.out.println("Enter value c:");
		int c = scan.nextInt();
		
		
		if (a<b && a<c) {
			System.out.println("Smallest Value is a");
		}
		
		else if (b<a && b<c) {
			System.out.println("Smallest Value is b");
		}

		else{
			System.out.println("Smallest Value is c");}
	}

}
