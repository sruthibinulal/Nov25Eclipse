package classroom.pkg;

import java.util.Scanner;

public class MinMaxMethod {
	static void min(int a,int b, int c) {
		
	int min = a;
	
	if(b<min)	{
		min = b;
	}
	if(c<min) {
		min=c;
	}
	System.out.println("Minimum is : "+min);
	}
	static void max(int a,int b, int c) {
		
		int max = a;
		
		if(b>max)	{
			max = b;
		}
		if(c>max) {
			max=c;
		}
		System.out.println("Maximum is : "+max);
		}
		public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter first Number : ");
		int num1 = scan.nextInt();
		
		System.out.println("Enter second Number : ");
		int num2 = scan.nextInt();
		
		System.out.println("Enter third Number : ");
		int num3 = scan.nextInt();
		
		min(num1,num2,num3);
		max(num1,num2,num3);
		
	}

}
