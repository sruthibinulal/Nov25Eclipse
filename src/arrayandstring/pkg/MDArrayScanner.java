package arrayandstring.pkg;

import java.util.Scanner;

public class MDArrayScanner {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner scan = new Scanner(System.in);
		System.out.println("Enter row Size : ");
		int size1= scan.nextInt();
		System.out.println("Enter column Size : ");
		int size2= scan.nextInt();
		
		
		
		System.out.println("Enter Array Elements : ");
		int arr[][] = new int[size1][size2];
		for(int i=0;i<size1;i++) {			
		for(int j=0;j<size2;j++) {
			arr[i][j]=scan.nextInt();
		}
		}
		System.out.println("Array Elements : ");
		for(int i=0;i<size1;i++) {
			for(int j=0;j<size2;j++) {
			
		
			System.out.print(arr[i][j]+"\t");
			
		}
			System.out.println();
	}

}
}
