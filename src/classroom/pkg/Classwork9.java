package classroom.pkg;
import java.util.Scanner;
public class Classwork9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the year : ");
		int p=scan.nextInt();
		
		
		if((p%4)==0) {
			System.out.println(p+" is leap year");
		}
		else {
			System.out.println(p+" not a leap year");
		}
		
		
	}

}
