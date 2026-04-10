package classroom.pkg;

public class SwapString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String P = "Lion";
		System.out.println("1st Word : "+P);
		String Q = "King";
		System.out.println("2nd Word : "+Q);
		
		String temp = P;
					P=Q;
					Q=temp;
					
		System.out.println("\n---------Swap Strings-------");		
		System.out.println("\n1st Word : "+P);
		System.out.println("2nd Word : "+Q);
		
	}

}
