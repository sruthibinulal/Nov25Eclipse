package classroom.pkg;
import java.util.Scanner;

public class ClassWork_34_AVG_Array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter Row size: ");
		int size = scan.nextInt();
		
		int arr[] = new int[size];
		System.out.println("Enter Numbers :");
		for(int i = 0;i<size;i++) {
			arr[i]=scan.nextInt();
			
		}
		scan.close();
		int sum=0;

		for(int i : arr) {
			sum= sum+i;
			
		}
		
	    System.out.println("Sum = "+sum);
	    float avg = sum/size;
	    System.out.println("\nAverage of the Numbers :  "+avg);
	    for(int i : arr) {
	    	if(i>avg) {
	    		
	    	System.out.print("\nNumbers greater than Avg : "+i);
	    	}
	    	
	    }
		
		}	
	}



