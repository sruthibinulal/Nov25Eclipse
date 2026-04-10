package classroom.pkg;
import java.util.Scanner;
public class ClassWork_31_OddorEven {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter a Number :");
		int A=scan.nextInt();
		
		if(A%2 == 0) {
			System.out.println("1");
		}
		else {
			System.out.println("0");
		}
	}

}
