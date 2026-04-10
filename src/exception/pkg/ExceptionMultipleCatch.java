package exception.pkg;

public class ExceptionMultipleCatch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int x = 10, y= 10;
		int arr[]= {1,2,3,4,5,6};
		System.out.println(x+y);
		System.out.println(arr[3]);
		try {
			System.out.println(x/y);
			System.out.println(arr[8]);
			System.out.println(y/x);
		}
		
		catch(ArithmeticException e1) {
		System.out.println(e1);
		}
		catch(ArrayIndexOutOfBoundsException e2) {
			System.out.println(e2);
		}
		catch(Exception e3) {
			System.out.println(e3);
		}
		for(int i = 0;i<arr.length;i++) {
			System.out.println(arr[i]);
		}
	}

}
