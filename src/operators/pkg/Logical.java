package operators.pkg;

public class Logical {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int A = 20, B = 50;
		
		//logical not
		boolean exp = A > B; // 20>50 = false
		System.out.println("exp = "+(!exp));
		
		//logical AND
		
		boolean X = A < B;
		boolean Y = A > B;
		System.out.println(X&&Y);
		
		//logical 
		 
		boolean P = A<B;
		boolean Q = B>A;
		
		System.out.println(P||Q);

	}

}
