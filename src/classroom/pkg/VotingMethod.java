package classroom.pkg;

import java.util.Scanner;

public class VotingMethod {
	static void votingAge(int age) {
		
		if(age>=18) {
			System.out.println("Eligible to Vote ");
		}
		else {
			System.out.println("Not Eligible");
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter Your Age : ");
		int ob = scan.nextInt();
		votingAge(ob);
	}

}
