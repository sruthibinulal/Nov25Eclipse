package exception.pkg;

public class ExceptionDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a = 10,b=0;
		
		try {
		System.out.println(a/b);
		}
		catch(ArithmeticException e) {
		System.out.println(e);
		}
		
		System.out.println("Hello...");

	}

}
