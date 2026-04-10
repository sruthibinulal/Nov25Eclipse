package operators.pkg;

public class Logicalwork {
	
public static void main(String args[]) {	
	
	int num1 = 10, num2= 20;
	
	boolean a = num1>num2;
	boolean b = num1 <= num2;
	System.out.println(!(a||b));
	
	System.out.println("Res = "+!(a&&b));
	
	System.out.println(!((a||b)&&(a||b)));
	
	
	System.out.println(!((a||b)||(a||b)));
	
	System.out.println(a);    // false
	
	System.out.println(b);    // true
	
	System.out.println(a&&b);   // false
	
	System.out.println((a&&b)||(a&&b)); // false
	
	System.out.println(!((a&&b)||(a&&b)));  // true
	
	
}
}
