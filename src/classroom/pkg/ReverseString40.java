package classroom.pkg;

public class ReverseString40 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String A = "DreamLand";
		String rev = " ";
		
		for(int i=A.length()-1;i>=0;i--) {
			rev = rev+A.charAt(i);
		}
		System.out.println("Original Word : "+A);
		System.out.println("Reversed Word : "+rev);
	}

}
