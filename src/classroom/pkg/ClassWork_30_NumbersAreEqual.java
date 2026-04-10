package classroom.pkg;
import java.util.Scanner;
public class ClassWork_30_NumbersAreEqual {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Enter First number A : ");
		int A = scan.nextInt();
		
		System.out.println("Enter number B : ");
		int B = scan.nextInt();
		
		System.out.println("Enter number C : ");
		int C = scan.nextInt();
		
		System.out.println("Enter number D : ");
		int D = scan.nextInt();
		
		if(A==B && B==C && C==D) {
			System.out.println("Numbers are Equal");
		}
		else {
			System.out.println("Numbers are not Equal");
		}

	}

}
