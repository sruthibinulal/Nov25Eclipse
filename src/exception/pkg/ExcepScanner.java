package exception.pkg;
import java.util.Scanner;
public class ExcepScanner {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter A Number : ");
		try {
			int s = scan.nextInt();
			
		}
		catch(Exception e) {
			System.out.println(e);
		}
		System.out.println("Welcome....");
		scan.close();
	}
	}

