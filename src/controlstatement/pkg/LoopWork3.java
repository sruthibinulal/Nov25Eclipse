package controlstatement.pkg;
import java.util.Scanner;
public class LoopWork3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	
		
		int a=0;
		int b=1;
		int c;
		Scanner scan= new Scanner(System.in);
		System.out.println("Enter a number:");
		
		int n = scan.nextInt();
		for(int i=1;i<=n;i++) {
			
			System.out.println(a);
			c=a+b;
			a=b;
			b=c;
			
						
		}

	}

}
