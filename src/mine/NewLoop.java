package mine;
import java.util.Scanner;

public class NewLoop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int x=1000;
		int y =2000;
		int z;
		
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter a number: ");
		
		int n = scan.nextInt();
		for(int i=1;i<=n;i++) {
			z = y-x;
			x=y;
			y=z;
			System.out.println(z);
		}

	}

}
