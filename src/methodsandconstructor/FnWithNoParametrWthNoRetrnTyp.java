package methodsandconstructor;
import java.util.Scanner;


public class FnWithNoParametrWthNoRetrnTyp {
	
	public static void addition() {
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Enter First Number : ");
		int num1 = scan.nextInt();
		
		System.out.println("Enter Second  Number : ");
		int num2 = scan.nextInt();
		
		int add = num1+num2;
		System.out.println("Result = "+add);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		addition();

	}

}
