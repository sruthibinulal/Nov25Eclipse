package classroom.pkg;
import java.util.Scanner;
public class Classwork_32_GreatestNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan = new Scanner (System.in);
		System.out.println("Enter a Number : ");
		int A = scan.nextInt();
		System.out.println("Enter Second Number : ");
		int B = scan.nextInt();
		System.out.println("Enter Third Number : ");
		int C = scan.nextInt();
		if(A>B && A>C) {
			System.out.println("Greatest Number :"+A);
		}
		else if (B>A && B>C) {
			System.out.println("Greatest Number :"+B);
		}
		else {
			System.out.println("Greatest Number :"+C);
		}

	}

}
