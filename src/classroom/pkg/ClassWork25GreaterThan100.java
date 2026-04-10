package classroom.pkg;
import java.util.Scanner;

public class ClassWork25GreaterThan100 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	
		Scanner scan= new Scanner(System.in);
		System.out.println("Enter a Number :");
		int i=scan.nextInt();
			scan.close();	
		if (i>100) {
			System.out.println("Number is greater than 100");
		}

		else if (i<100) {
			System.out.println("Number is less than 100");
		}
		else {
			System.out.println("Number is 100");
		}
	}

}
