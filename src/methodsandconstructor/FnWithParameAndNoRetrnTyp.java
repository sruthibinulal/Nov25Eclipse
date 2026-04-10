package methodsandconstructor;

import java.util.Scanner;

public class FnWithParameAndNoRetrnTyp {
	
	public void areaOfRectangle(int l,int b) {
		int area = l*b;
		System.out.println(area);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		FnWithParameAndNoRetrnTyp ob = new FnWithParameAndNoRetrnTyp();
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter Length :");
		int length = scan.nextInt();
		System.out.println("Enter Breadth : ");
		int breadth = scan.nextInt();
		ob.areaOfRectangle(length, breadth);
		
		//ob.areaOfRectangle(4,5);

	}

}
