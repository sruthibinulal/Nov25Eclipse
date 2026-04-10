package arrayandstring.pkg;
import java.util.Scanner;

public class SDArrayinitialization {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter Size : ");
		int size= scan.nextInt();
		
		int arr[] = new int[size];
		
		System.out.println("Enter Array Elements : ");
		for(int i=0;i<size;i++) {
			arr[i]=scan.nextInt();
			
		}
		System.out.println("Array Elements : ");
		for(int i=0;i<size;i++) {
			System.out.println(arr[i]);
			
		}
		
		

	}

}
