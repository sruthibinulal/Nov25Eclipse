package classroom.pkg;
import java.util.Scanner;

public class Classwork28LeapYear {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter a year");
		int Year = scan.nextInt();
		if(Year%4 ==0) {
			System.out.println(Year+" is a Leap Year");
			
		}
		else {
			System.out.println(Year+" is not a Leap Year");
		}
	}

}
