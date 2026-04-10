package classroom.pkg;
import java.util.Scanner;
public class ClassWork29_Compare2Numbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Enter First Integer A:");
		int A = scan.nextInt();
		System.out.println("Enter Second Integer B:");
		int B = scan.nextInt();
		
		if(A<B) {
			System.out.println(A+" < "+B);
		}
		if(A != B) {
			System.out.println(A+" != "+B);
		}
		if(A <= B) {
			System.out.println(A+" <= "+B);
		}
		if(A >= B) {
			System.out.println(A+ " >= "+B);
		}
		if(A > B) {
			System.out.println(A +" > "+B);
		}
	}

}
