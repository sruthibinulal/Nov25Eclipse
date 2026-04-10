package mine.pkg;
import java.util.Scanner;

public class prac1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	Scanner scan = new Scanner(System.in);
	System.out.println("Enter 1st num : ");
	int a = scan.nextInt();
	
	System.out.println("Enter 2nd num : ");
	int b = scan.nextInt();
	
	System.out.println("Enter 2nd num : ");
	int c = scan.nextInt();
	
	
	boolean p = ((a + b) == c || (b + c) == a || (c + a) == b);
	System.out.println(p);
	
	}
	}


