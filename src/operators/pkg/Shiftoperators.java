package operators.pkg;

public class Shiftoperators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int x = 10, y= -10;
		
		System.out.println(Integer.toBinaryString(x));
		System.out.println(x<<2); //  left shift
		System.out.println(x>>2);  // right shift
		System.out.println(x>>>2);  //unsigned right shift
		
		System.out.println(y<<2); //  left shift
		System.out.println(y>>2);  // right shift
		System.out.println(y>>>2);  //unsigned right shift
	}

}
