package exception.pkg;

public class ArithmeticMethodExcep {
	
	public void arithmeticPro() {
		int a= 10,b= 0,div;
		try {
			div = a/b;
			System.out.println(div);
		}
		catch(Exception e) {
			System.out.println(e);
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArithmeticMethodExcep ob = new ArithmeticMethodExcep();
		ob.arithmeticPro();	
		
		System.out.println("Hello World....");

	}

}
