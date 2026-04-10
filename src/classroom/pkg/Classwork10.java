package classroom.pkg;

public class Classwork10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int D =  (101 + 0) / 3;
		System.out.println("D = "+D);
		
		double X = (3.0e-6 * 10000000.1);
		System.out.println("X = "+X);
		
		int num1 = 15, num2 = 25;
		boolean res = num1<=num2;   //true
		boolean next = num1!=num2;  //true
		System.out.println("res&&next = "+(res&&next));
		
		boolean p = num1>num2;  //false
		boolean q = num2>num1;   //true
		System.out.println("p&&q = "+(p&&q));
		
		
		boolean r = num1==num2;
		System.out.println("(p&&r)||(res&&next) = ");
		System.out.println((p&&r)||(res&&next));
		
		
		System.out.println("(p||r)&&(res&&next) =");
		System.out.println((p||r)&&(res&&next));
		
	}

}
