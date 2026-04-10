package exception.pkg;
import java.util.Scanner;

public class VottingPro {

	public static void main(String[] args) throws AgelimitExcep{
		// TODO Auto-generated method stub
	
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter your Age :");
		int sc = scan.nextInt();
		
		try {
		if (sc<18) {
			throw new AgelimitExcep("Not Eligible");
		}
			else {
				System.out.println("Eligible to vote ");
			}
		}
		catch(Exception e) {
			System.out.println(e);
		}
		System.out.println("Hai");
		}
	}


